package com.catering.finance.mapper;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface InvoiceMapper {

    InvoiceResponseDTO toResponseDTO(Invoice Invoice);

    Invoice toEntity(InvoiceRequestDTO invoiceDTO);

    Invoice updateEntityFromDto(InvoiceRequestDTO dto, @MappingTarget Invoice existing);
}
