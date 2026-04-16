package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PreInvoiceMapper;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.PreInvoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PreInvoiceService {

    private final PreInvoiceRepository preInvoiceRepository;
    private final PreInvoiceMapper preInvoiceMapper;

    public PreInvoiceService(PreInvoiceRepository preInvoiceRepository,
                             PreInvoiceMapper preInvoiceMapper){
        this.preInvoiceRepository = preInvoiceRepository;
        this.preInvoiceMapper = preInvoiceMapper;
    }

    public List<PreInvoiceResponseDTO> getAllPreInvoices(){
        return preInvoiceRepository.findAll().stream()
                .map(preInvoiceMapper::toResponseDTO)
                .toList();
    }

    public PreInvoiceResponseDTO getPreInvoiceById(Integer id){
        return preInvoiceRepository.findById(id)
                .map(preInvoiceMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PreInvoice not found with id: " + id));
    }

    @Transactional
    public PreInvoiceResponseDTO createPreInvoice(PreInvoiceRequestDTO dto) {
        PreInvoice entity = preInvoiceMapper.toEntity(dto);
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
}
