package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PaymentMapper;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.InvoiceRepository;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PreInvoiceRepository preInvoiceRepository;
    private final PaymentTypeRepository  paymentTypeRepository;
    private final InvoiceRepository invoiceRepository;

    private final PaymentMapper paymentMapper;

    public PaymentService(PaymentRepository paymentRepository,
                          PaymentMapper paymentMapper,
                          PreInvoiceRepository preInvoiceRepository,
                          PaymentTypeRepository paymentTypeRepository,
                          InvoiceRepository invoiceRepository){
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.preInvoiceRepository = preInvoiceRepository;
        this.paymentTypeRepository = paymentTypeRepository;
        this.invoiceRepository = invoiceRepository;
    }

    public Page<PaymentResponseDTO> getAllPayments(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return paymentRepository.findAll(pageable)
                .map(paymentMapper::toResponseDTO);
    }

    public PaymentResponseDTO getPaymentById(Integer id){
        return paymentRepository.findById(id)
                .map(paymentMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found with id: " + id));
    }

    public List<PaymentResponseDTO> getPaymentsByEventId(Long eventId) {
        return paymentRepository.findByEventId(eventId)
                .stream()
                .map(paymentMapper::toResponseDTO)
                .toList();
    }

    @Transactional
    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {

        Payment entity = paymentMapper.toEntity(dto);

        if (dto.getPreInvoiceId() != null) {
            PreInvoice preInvoice = preInvoiceRepository.findById(dto.getPreInvoiceId())
                    .orElseThrow(() -> new ResourceNotFoundException("PreInvoice not found"));
            entity.setPreInvoice(preInvoice);
        }

        PaymentType paymentType = paymentTypeRepository.findById(dto.getPaymentTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("PaymentType not found"));
        entity.setPaymentType(paymentType);

        if (dto.getInvoiceId() != null) {
            Invoice invoice = invoiceRepository.findById(dto.getInvoiceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));
            entity.setInvoice(invoice);
        }

        Payment saved = paymentRepository.save(entity);
        return paymentMapper.toResponseDTO(saved);
    }

    @Transactional
    public PaymentResponseDTO updatePayment(Integer id, PaymentRequestDTO dto) {

        Payment existing = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. Payment not found with id: " + id));

        paymentMapper.updateEntityFromDto(dto, existing);

        return paymentMapper.toResponseDTO(existing);
    }

    @Transactional
    public void deletePayment(Integer id) {
        Payment existing = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. Payment not found with id: " + id));

        paymentRepository.delete(existing);
    }

}
