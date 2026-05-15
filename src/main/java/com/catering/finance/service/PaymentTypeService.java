package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PaymentTypeMapper;
import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.repository.PaymentTypeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentTypeService {
    private final PaymentTypeRepository paymentTypeRepository;
    private final PaymentTypeMapper paymentTypeMapper;

    public PaymentTypeService(PaymentTypeRepository paymentTypeRepository,
                           PaymentTypeMapper paymentTypeMapper){
        this.paymentTypeRepository = paymentTypeRepository;
        this.paymentTypeMapper = paymentTypeMapper;
    }

    public Page<PaymentTypeResponseDTO> getAllPaymentTypes(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return paymentTypeRepository.findAll(pageable)
                .map(paymentTypeMapper::toResponseDTO);
    }

    public PaymentTypeResponseDTO getPaymentTypeById(Integer id){
        return paymentTypeRepository.findById(id)
                .map(paymentTypeMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment type not found with id: " + id));
    }

    @Transactional
    public PaymentTypeResponseDTO createPaymentType(PaymentTypeRequestDTO dto) {
        PaymentType entity = paymentTypeMapper.toEntity(dto);
        PaymentType saved = paymentTypeRepository.save(entity);
        return paymentTypeMapper.toResponseDTO(saved);
    }

    @Transactional
    public PaymentTypeResponseDTO updatePaymentType(Integer id, PaymentTypeRequestDTO dto) {

        PaymentType existing = paymentTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. Payment type not found with id: " + id));

        paymentTypeMapper.updateEntityFromDto(dto, existing);

        return paymentTypeMapper.toResponseDTO(existing);
    }

    @Transactional
    public void deletePaymentType(Integer id) {
        PaymentType existing = paymentTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. Payment type not found with id: " + id));

        paymentTypeRepository.delete(existing);
    }
}
