package com.catering.finance.mapper;

import com.catering.finance.model.dto.ItemTypeRequestDTO;
import com.catering.finance.model.dto.ItemTypeResponseDTO;
import com.catering.finance.model.entity.ItemType;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel =  "spring")
public interface ItemTypeMapper {
    ItemTypeResponseDTO toResponseDTO(ItemType ItemType);

    ItemType toEntity(ItemTypeRequestDTO itemTypeDTO);

    ItemType updateEntityFromDto(ItemTypeRequestDTO dto, @MappingTarget ItemType existing);
}
