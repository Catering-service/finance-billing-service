package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PreInvoiceMapper;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.PreInvoiceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PreInvoiceService {

    private final PreInvoiceRepository preInvoiceRepository;
    private final PreInvoiceMapper preInvoiceMapper;

    public PreInvoiceService(PreInvoiceRepository preInvoiceRepository,
                             PreInvoiceMapper preInvoiceMapper){
        this.preInvoiceRepository = preInvoiceRepository;
        this.preInvoiceMapper = preInvoiceMapper;
    }

    public Page<PreInvoiceResponseDTO> getAllPreInvoices(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return preInvoiceRepository.findAll(pageable)
                .map(preInvoiceMapper::toResponseDTO);
    }

    public PreInvoiceResponseDTO getPreInvoiceById(Integer id){
        return preInvoiceRepository.findById(id)
                .map(preInvoiceMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PreInvoice not found with id: " + id));
    }

    @Transactional
    public PreInvoiceResponseDTO createPreInvoice(PreInvoiceRequestDTO dto, String userEmail) {
        PreInvoice entity = preInvoiceMapper.toEntity(dto);
        entity.setIssueDate(LocalDateTime.now());
        entity.setUserEmail(userEmail);
        entity.setExtraData(dto.getExtraData());

        PreInvoice saved = preInvoiceRepository.save(entity);
        return preInvoiceMapper.toResponseDTO(saved);
    }



    @Transactional
    public PreInvoiceResponseDTO updatePreInvoice(Integer id, PreInvoiceRequestDTO dto) {

        PreInvoice existing = preInvoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. PreInvoice not found with id: " + id));

        preInvoiceMapper.updateEntityFromDto(dto, existing);

        return preInvoiceMapper.toResponseDTO(preInvoiceRepository.save(existing));
    }

    @Transactional
    public void deletePreInvoice(Integer id) {
        PreInvoice existing = preInvoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. PreInvoice not found with id: " + id));

        preInvoiceRepository.delete(existing);
    }

    public Page<PreInvoiceResponseDTO> getPreInvoicesByUser(
            String userEmail, int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return preInvoiceRepository.findByUserEmail(userEmail, pageable)
                .map(preInvoiceMapper::toResponseDTO);
    }
}
