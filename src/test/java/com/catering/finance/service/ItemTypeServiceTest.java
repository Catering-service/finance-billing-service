package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.ItemTypeMapper;
import com.catering.finance.model.dto.ItemTypeRequestDTO;
import com.catering.finance.model.dto.ItemTypeResponseDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.ItemTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class ItemTypeServiceTest {

    @Mock
    private ItemTypeRepository itemTypeRepository;

    @Mock
    private ItemTypeMapper itemTypeMapper;

    @InjectMocks
    private ItemTypeService itemTypeService;

    private ItemType itemType;
    private ItemTypeRequestDTO requestDTO;
    private ItemTypeResponseDTO responseDTO;


    @BeforeEach
    void setUp() {

        itemType = new ItemType();
        itemType.setId(1);
        itemType.setName("New item type");

        requestDTO = new ItemTypeRequestDTO("New item type", new BigDecimal(50), "Catering");

        responseDTO = new ItemTypeResponseDTO(30, "New item type", new BigDecimal(50), "Catering");
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        ItemType itemType2 = new ItemType();
        itemType2.setId(2);

        List<ItemType> itemTypes = List.of(itemType, itemType2);

        when(itemTypeRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(itemTypes));

        when(itemTypeMapper.toResponseDTO(itemType))
                .thenReturn(responseDTO);

        when(itemTypeMapper.toResponseDTO(itemType2))
                .thenReturn(new ItemTypeResponseDTO(40, "New item type", new BigDecimal(50), "Catering"));

        // WHEN
        Page<ItemTypeResponseDTO> result =
                itemTypeService.getAllItemTypes(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(itemTypeRepository).findAll(any(Pageable.class));
    }

    @Test
    void getById_ShouldReturnInvoiceDTO() {

        // GIVEN
        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.of(itemType));

        when(itemTypeMapper.toResponseDTO(itemType))
                .thenReturn(responseDTO);

        // WHEN
        ItemTypeResponseDTO result = itemTypeService.getItemTypeById(1);

        // THEN
        assertNotNull(result);
        assertEquals("New item type", result.getName());

        verify(itemTypeRepository, times(1)).findById(1);
    }

    @Test
    void getById_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> itemTypeService.getItemTypeById(1));

        assertEquals(
                "Item type not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void create_ShouldReturnSavedInvoiceDTO() {

        // GIVEN
        when(itemTypeMapper.toEntity(any(ItemTypeRequestDTO.class)))
                .thenReturn(itemType);

        when(itemTypeRepository.save(any(ItemType.class)))
                .thenReturn(itemType);

        when(itemTypeMapper.toResponseDTO(any(ItemType.class)))
                .thenReturn(responseDTO);

        // WHEN
        ItemTypeResponseDTO result =
                itemTypeService.createItemType(requestDTO);

        // THEN
        assertNotNull(result);
        assertEquals("New item type", result.getName());

        verify(itemTypeRepository).save(any(ItemType.class));
    }

    @Test
    void update_ShouldReturnUpdatedDTO() {

        // GIVEN
        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.of(itemType));

        when(itemTypeMapper.toResponseDTO(any(ItemType.class)))
                .thenReturn(responseDTO);

        // WHEN
        ItemTypeResponseDTO result =
                itemTypeService.updateItemType(1, requestDTO);

        // THEN
        assertNotNull(result);

        verify(itemTypeRepository).findById(1);
        verify(itemTypeMapper).updateEntityFromDto(requestDTO, itemType);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(itemTypeRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> itemTypeService.updateItemType(99, requestDTO));

        assertEquals(
                "Cannot update. Item type not found with id: 99",
                exception.getMessage()
        );

        verify(itemTypeMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void delete_ShouldCallDelete() {

        // GIVEN
        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.of(itemType));

        doNothing().when(itemTypeRepository).delete(itemType);

        // WHEN
        itemTypeService.deleteItemType(1);

        // THEN
        verify(itemTypeRepository, times(1))
                .delete(itemType);
    }

    @Test
    void delete_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(ResourceNotFoundException.class,
                () -> itemTypeService.deleteItemType(1));

        verify(itemTypeRepository, never())
                .delete(any(ItemType.class));
    }
}
