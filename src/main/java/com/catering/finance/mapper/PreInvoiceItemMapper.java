package com.catering.finance.mapper;

import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.model.entity.PreInvoiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PreInvoiceItemMapper {

    @Mapping(target = "originalUnitPrice", source = "originalUnitPrice")
    @Mapping(target = "discountPercent", source = "discountPercent")
    PreInvoiceItemResponseDTO toResponseDTO(PreInvoiceItem preInvoiceItem);

    @Mapping(target = "preInvoice", ignore = true)
    @Mapping(target = "itemType", ignore = true)
    @Mapping(target = "unitPrice", source = "unitPrice")
    @Mapping(target = "totalAmount", source = "totalAmount")
    @Mapping(target = "originalUnitPrice", source = "originalUnitPrice")
    @Mapping(target = "discountPercent", source = "discountPercent")
    PreInvoiceItem toEntity(PreInvoiceItemRequestDTO preInvoiceItemDTO);

    @Mapping(target = "unitPrice", source = "unitPrice")
    @Mapping(target = "totalAmount", source = "totalAmount")
    @Mapping(target = "originalUnitPrice", source = "originalUnitPrice")
    @Mapping(target = "discountPercent", source = "discountPercent")
    PreInvoiceItem updateEntityFromDto(PreInvoiceItemRequestDTO dto, @MappingTarget PreInvoiceItem existing);
}