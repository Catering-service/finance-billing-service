package com.catering.finance.mapper;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    @Mapping(source = "eventName", target = "eventName")
    Invoice toEntity(InvoiceRequestDTO invoiceDTO);

    @Mapping(source = "eventName", target = "eventName")
    InvoiceResponseDTO toResponseDTO(Invoice invoice);

    @Mapping(source = "eventName", target = "eventName")
    Invoice updateEntityFromDto(InvoiceRequestDTO dto, @MappingTarget Invoice existing);
}