package com.catering.finance.mapper;

import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface PaymentMapper {

    PaymentResponseDTO toResponseDTO(Payment Payment);

    @Mapping(target = "preInvoice", ignore = true)
    @Mapping(target = "paymentType", ignore = true)
    @Mapping(target = "invoice", ignore = true)
    Payment toEntity(PaymentRequestDTO paymentDTO);

    Payment updateEntityFromDto(PaymentRequestDTO dto, @MappingTarget Payment existing);
}
