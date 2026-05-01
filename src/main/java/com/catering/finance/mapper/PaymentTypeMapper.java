package com.catering.finance.mapper;

import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.model.entity.PaymentType;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface PaymentTypeMapper {
    PaymentTypeResponseDTO toResponseDTO(PaymentType PaymentType);

    PaymentType toEntity(PaymentTypeRequestDTO paymentTypeDTO);

    PaymentType updateEntityFromDto(PaymentTypeRequestDTO dto, @MappingTarget PaymentType existing);
}
