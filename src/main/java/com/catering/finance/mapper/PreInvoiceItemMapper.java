package com.catering.finance.mapper;

import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.model.entity.PreInvoiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface PreInvoiceItemMapper {
    PreInvoiceItemResponseDTO toResponseDTO(PreInvoiceItem PreInvoiceItem);

    @Mapping(target = "preInvoice", ignore = true)
    @Mapping(target = "itemType", ignore = true)
    PreInvoiceItem toEntity(PreInvoiceItemRequestDTO preInvoiceItemDTO);

    PreInvoiceItem updateEntityFromDto(PreInvoiceItemRequestDTO dto, @MappingTarget PreInvoiceItem existing);
}
