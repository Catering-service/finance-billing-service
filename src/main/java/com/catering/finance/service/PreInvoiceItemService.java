package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PreInvoiceItemMapper;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.model.entity.PreInvoiceItem;
import com.catering.finance.repository.ItemTypeRepository;
import com.catering.finance.repository.PreInvoiceItemRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PreInvoiceItemService {

    private final PreInvoiceItemRepository preInvoiceItemRepository;
    private final PreInvoiceRepository preInvoiceRepository;
    private final ItemTypeRepository itemTypeRepository;
    private final PreInvoiceItemMapper preInvoiceItemMapper;

    public PreInvoiceItemService(PreInvoiceItemRepository preInvoiceItemRepository,
                                 PreInvoiceItemMapper preInvoiceItemMapper,
                                 PreInvoiceRepository preInvoiceRepository,
                                 ItemTypeRepository itemTypeRepository){
        this.preInvoiceItemRepository = preInvoiceItemRepository;
        this.preInvoiceItemMapper = preInvoiceItemMapper;
        this.preInvoiceRepository = preInvoiceRepository;
        this.itemTypeRepository = itemTypeRepository;
    }

    public Page<PreInvoiceItemResponseDTO> getAllPreInvoiceItems(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return preInvoiceItemRepository.findAll(pageable)
                .map(preInvoiceItemMapper::toResponseDTO);
    }

    public PreInvoiceItemResponseDTO getPreInvoiceItemById(Integer id){
        return preInvoiceItemRepository.findById(id)
                .map(preInvoiceItemMapper::toResponseDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PreInvoice item not found with id: " + id));
    }

    @Transactional
    public PreInvoiceItemResponseDTO createPreInvoiceItem(PreInvoiceItemRequestDTO dto) {

        PreInvoiceItem entity = preInvoiceItemMapper.toEntity(dto);

        PreInvoice preInvoice = preInvoiceRepository.findById(dto.getPreInvoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("PreInvoice item not found"));

        ItemType itemType = itemTypeRepository.findById(dto.getItemTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("ItemType not found"));

        entity.setPreInvoice(preInvoice);
        entity.setItemType(itemType);
        entity.setOriginalUnitPrice(dto.getOriginalUnitPrice());
        entity.setDiscountPercent(dto.getDiscountPercent());

        PreInvoiceItem saved = preInvoiceItemRepository.save(entity);

        return preInvoiceItemMapper.toResponseDTO(saved);
    }

    @Transactional
    public PreInvoiceItemResponseDTO updatePreInvoiceItem(Integer id, PreInvoiceItemRequestDTO dto) {

        PreInvoiceItem existing = preInvoiceItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot update. PreInvoice item not found with id: " + id));

        preInvoiceItemMapper.updateEntityFromDto(dto, existing);

        return preInvoiceItemMapper.toResponseDTO(existing);
    }

    @Transactional
    public void deletePreInvoiceItem(Integer id) {
        PreInvoiceItem existing = preInvoiceItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cannot delete. PreInvoice item not found with id: " + id));

        preInvoiceItemRepository.delete(existing);
    }

    public List<PreInvoiceItemResponseDTO> getItemsByPreInvoiceId(Integer preInvoiceId) {
        return preInvoiceItemRepository.findByPreInvoiceId(preInvoiceId)
                .stream()
                .map(preInvoiceItemMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

}
