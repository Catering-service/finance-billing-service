package com.catering.finance.mapper;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    Invoice toEntity(InvoiceRequestDTO invoiceDTO);

    @Mapping(target = "preInvoiceNumber", expression = "java(invoice.getPreInvoice() != null ? invoice.getPreInvoice().getPreInvoiceNumber() : \"\")")
    InvoiceResponseDTO toResponseDTO(Invoice invoice);

    Invoice updateEntityFromDto(InvoiceRequestDTO dto, @MappingTarget Invoice existing);
}