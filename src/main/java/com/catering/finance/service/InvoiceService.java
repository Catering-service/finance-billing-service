package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.InvoiceMapper;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.repository.InvoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceMapper invoiceMapper;

    public InvoiceService(InvoiceRepository invoiceRepository,
                          InvoiceMapper invoiceMapper){
        this.invoiceRepository = invoiceRepository;
        this.invoiceMapper = invoiceMapper;
    }

    public List<InvoiceResponseDTO> getAllInvoices(){
        return invoiceRepository.findAll().stream()
                .map(invoiceMapper::toResponseDTO)
                .toList();
    }

    public InvoiceResponseDTO getInvoiceById(Integer id){
        return invoiceRepository.findById(id)
                .map(invoiceMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invoice not found with id: " + id));
    }

    @Transactional
    public InvoiceResponseDTO createInvoice(InvoiceRequestDTO dto) {
        Invoice entity = invoiceMapper.toEntity(dto);
        Invoice saved = invoiceRepository.save(entity);
        return invoiceMapper.toResponseDTO(saved);
    }

    @Transactional
    public InvoiceResponseDTO updateInvoice(Integer id, InvoiceRequestDTO dto) {

        Invoice existing = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. Invoice not found with id: " + id));

        invoiceMapper.updateEntityFromDto(dto, existing);

        return invoiceMapper.toResponseDTO(existing);
    }

    @Transactional
    public void deleteInvoice(Integer id) {
        Invoice existing = invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. Invoice not found with id: " + id));

        invoiceRepository.delete(existing);
    }

}
