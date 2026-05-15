package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.ItemTypeMapper;
import com.catering.finance.model.dto.ItemTypeRequestDTO;
import com.catering.finance.model.dto.ItemTypeResponseDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.repository.ItemTypeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ItemTypeService {

    private final ItemTypeRepository itemTypeRepository;
    private final ItemTypeMapper itemTypeMapper;

    public ItemTypeService(ItemTypeRepository itemTypeRepository,
                           ItemTypeMapper itemTypeMapper){
        this.itemTypeRepository = itemTypeRepository;
        this.itemTypeMapper = itemTypeMapper;
    }

    public Page<ItemTypeResponseDTO> getAllItemTypes(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return itemTypeRepository.findAll(pageable)
                .map(itemTypeMapper::toResponseDTO);
    }

    public ItemTypeResponseDTO getItemTypeById(Integer id){
        return itemTypeRepository.findById(id)
                .map(itemTypeMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Item type not found with id: " + id));
    }

    @Transactional
    public ItemTypeResponseDTO createItemType(ItemTypeRequestDTO dto) {
        ItemType entity = itemTypeMapper.toEntity(dto);
        ItemType saved = itemTypeRepository.save(entity);
        return itemTypeMapper.toResponseDTO(saved);
    }

    @Transactional
    public ItemTypeResponseDTO updateItemType(Integer id, ItemTypeRequestDTO dto) {

        ItemType existing = itemTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. Item type not found with id: " + id));

        itemTypeMapper.updateEntityFromDto(dto, existing);

        return itemTypeMapper.toResponseDTO(existing);
    }

    @Transactional
    public void deleteItemType(Integer id) {
        ItemType existing = itemTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. Item type not found with id: " + id));

        itemTypeRepository.delete(existing);
    }

}
