package com.catering.finance.mapper;

import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PreInvoiceMapper {

    @Mapping(target = "extraData", source = "extraData")
    PreInvoiceResponseDTO toResponseDTO(PreInvoice preInvoice);

    PreInvoice toEntity(PreInvoiceRequestDTO preInvoiceDTO);

    PreInvoice updateEntityFromDto(PreInvoiceRequestDTO dto, @MappingTarget PreInvoice existing);
}