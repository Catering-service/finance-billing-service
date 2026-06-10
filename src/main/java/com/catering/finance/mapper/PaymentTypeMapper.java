package com.catering.finance.mapper;

import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.model.entity.PaymentType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface PaymentTypeMapper {
    @Mapping(source = "name", target = "name")
    PaymentTypeResponseDTO toResponseDTO(PaymentType paymentType);

    PaymentType toEntity(PaymentTypeRequestDTO paymentTypeDTO);

    PaymentType updateEntityFromDto(PaymentTypeRequestDTO dto, @MappingTarget PaymentType existing);
}
