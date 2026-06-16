package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.InvoiceMapper;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.repository.InvoiceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceMapper invoiceMapper;
    private final EmailService emailService;

    public InvoiceService(InvoiceRepository invoiceRepository,
                          InvoiceMapper invoiceMapper,
                          EmailService emailService) {
        this.invoiceRepository = invoiceRepository;
        this.invoiceMapper = invoiceMapper;
        this.emailService = emailService;
    }

    public Page<InvoiceResponseDTO> getAllInvoices(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return invoiceRepository.findAll(pageable)
                .map(invoiceMapper::toResponseDTO);
    }

    public InvoiceResponseDTO getInvoiceById(Integer id) {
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

    @Transactional
    public InvoiceResponseDTO createAndSend(InvoiceRequestDTO dto, String userEmail) {
        Invoice entity = invoiceMapper.toEntity(dto);
        entity.setStatus("PENDING");
        entity.setUserEmail(userEmail);
        // Generate unique invoice number
        entity.setInvoiceNumber("INV-" + System.currentTimeMillis());
        Invoice saved = invoiceRepository.save(entity);
        InvoiceResponseDTO response = invoiceMapper.toResponseDTO(saved);
        // Copy extended fields from request to response for email
        response.setEventDate(dto.getEventDate());
        response.setEventLocation(dto.getEventLocation());
        response.setGuestCount(dto.getGuestCount());
        response.setPricePerGuest(dto.getPricePerGuest());
        response.setMenuTotal(dto.getMenuTotal());
        response.setSubtotalBeforeDiscount(dto.getSubtotalBeforeDiscount());
        response.setLoyaltyDiscountPercent(dto.getLoyaltyDiscountPercent());
        response.setLoyaltyDiscountAmount(dto.getLoyaltyDiscountAmount());
        response.setMenuItems(dto.getMenuItems());
        response.setLoyaltyPoints(dto.getLoyaltyPoints());
        try {
            emailService.sendInvoice(userEmail, response);
        } catch (Exception e) {
            // Email failure shouldn't break the invoice creation
            // System.err.println("Email sending failed: " + e.getMessage());
        }
        return response;
    }

    @Transactional
    public InvoiceResponseDTO createInvoice(InvoiceRequestDTO dto, String userEmail) {
        Invoice entity = invoiceMapper.toEntity(dto);
        entity.setStatus("PENDING");
        entity.setUserEmail(userEmail);
        Invoice saved = invoiceRepository.save(entity);
        return invoiceMapper.toResponseDTO(saved);
    }

    public Page<InvoiceResponseDTO> getInvoicesByUser(
            String userEmail, int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return invoiceRepository.findByUserEmail(userEmail, pageable)
                .map(invoiceMapper::toResponseDTO);
    }


}
