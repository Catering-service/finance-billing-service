package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PreInvoiceItemMapper;
import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.model.entity.*;
import com.catering.finance.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

public class PreInvoiceItemServiceTest {

    @Mock
    private PreInvoiceItemRepository preInvoiceItemRepository;

    @Mock
    private PreInvoiceRepository preInvoiceRepository;

    @Mock
    private ItemTypeRepository itemTypeRepository;

    @Mock
    private PreInvoiceItemMapper preInvoiceItemMapper;

    @InjectMocks
    private PreInvoiceItemService preInvoiceItemService;

    private PreInvoiceItem preInvoiceItem;
    private PreInvoiceItemRequestDTO requestDTO;
    private PreInvoiceItemResponseDTO responseDTO;

    private PreInvoice preInvoice;
    private ItemType itemType;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        preInvoice = new PreInvoice();
        preInvoice.setId(1);

        itemType = new ItemType();
        itemType.setId(1);


        preInvoiceItem = new PreInvoiceItem();
        preInvoiceItem.setId(1);
        preInvoiceItem.setPreInvoice(preInvoice);
        preInvoiceItem.setDescription("Description");
        preInvoiceItem.setItemType(itemType);
        preInvoiceItem.setQuantity(12);
        preInvoiceItem.setUnit_price(new BigDecimal("1000"));
        preInvoiceItem.setTotal_amount(new BigDecimal("12000"));

        requestDTO = new PreInvoiceItemRequestDTO(
                1,
                "Description",
                1,
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        responseDTO = new PreInvoiceItemResponseDTO(
                1,
                new PreInvoice(),
                "Description",
                new ItemType(),
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        PreInvoiceItem preInvoiceItem2 = new PreInvoiceItem();
        preInvoiceItem2.setId(2);

        List<PreInvoiceItem> preInvoiceItems = List.of(preInvoiceItem, preInvoiceItem2);

        when(preInvoiceItemRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(preInvoiceItems));

        when(preInvoiceItemMapper.toResponseDTO(preInvoiceItem))
                .thenReturn(responseDTO);

        when(preInvoiceItemMapper.toResponseDTO(preInvoiceItem2))
                .thenReturn(new PreInvoiceItemResponseDTO(
                        3,
                        new PreInvoice(),
                        "Description",
                        new ItemType(),
                        12,
                        new BigDecimal("1000"),
                        new BigDecimal("12000")
                ));

        // WHEN
        Page<PreInvoiceItemResponseDTO> result =
                preInvoiceItemService.getAllPreInvoiceItems(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(preInvoiceItemRepository).findAll(any(Pageable.class));
    }

    @Test
    void getPreInvoiceItemById_ShouldReturnDTO() {

        when(preInvoiceItemRepository.findById(1))
                .thenReturn(Optional.of(preInvoiceItem));

        when(preInvoiceItemMapper.toResponseDTO(preInvoiceItem))
                .thenReturn(responseDTO);

        PreInvoiceItemResponseDTO result = preInvoiceItemService.getPreInvoiceItemById(1);

        assertNotNull(result);

        verify(preInvoiceItemRepository).findById(1);
        verify(preInvoiceItemMapper).toResponseDTO(preInvoiceItem);
    }

    @Test
    void getPreInvoiceItemById_WhenMissing_ShouldThrowException() {

        when(preInvoiceItemRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceItemService.getPreInvoiceItemById(1));

        assertEquals(
                "PreInvoice item not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void createPreInvoiceItem_ShouldCreateAndReturnDTO() {

        when(preInvoiceItemMapper.toEntity(requestDTO))
                .thenReturn(preInvoiceItem);

        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.of(preInvoice));

        when(itemTypeRepository.findById(1))
                .thenReturn(Optional.of(itemType));


        when(preInvoiceItemRepository.save(preInvoiceItem))
                .thenReturn(preInvoiceItem);

        when(preInvoiceItemMapper.toResponseDTO(preInvoiceItem))
                .thenReturn(responseDTO);

        PreInvoiceItemResponseDTO result =
                preInvoiceItemService.createPreInvoiceItem(requestDTO);

        assertNotNull(result);

        assertEquals(preInvoice, preInvoiceItem.getPre_invoice());
        assertEquals(itemType, preInvoiceItem.getItem_type());

        verify(preInvoiceItemRepository).save(preInvoiceItem);
    }

    @Test
    void createPreInvoiceItem_WhenPreInvoiceMissing_ShouldThrowException() {

        when(preInvoiceItemMapper.toEntity(requestDTO))
                .thenReturn(preInvoiceItem);

        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceItemService.createPreInvoiceItem(requestDTO));

        assertEquals("PreInvoice item not found", exception.getMessage());

        verify(preInvoiceItemRepository, never()).save(any());
    }

    @Test
    void updatePreInvoiceItem_ShouldUpdateEntity() {

        when(preInvoiceItemRepository.findById(1))
                .thenReturn(Optional.of(preInvoiceItem));

        when(preInvoiceItemMapper.toResponseDTO(preInvoiceItem))
                .thenReturn(responseDTO);

        PreInvoiceItemResponseDTO result =
                preInvoiceItemService.updatePreInvoiceItem(1, requestDTO);

        assertNotNull(result);

        verify(preInvoiceItemMapper)
                .updateEntityFromDto(requestDTO, preInvoiceItem);

        verify(preInvoiceItemMapper)
                .toResponseDTO(preInvoiceItem);
    }

    @Test
    void updatePreInvoiceItem_WhenMissing_ShouldThrowException() {

        when(preInvoiceItemRepository.findById(99))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceItemService.updatePreInvoiceItem(99, requestDTO));

        assertEquals(
                "Cannot update. PreInvoice item not found with id: 99",
                exception.getMessage()
        );

        verify(preInvoiceItemMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void deletePreInvoiceItem_ShouldDeleteEntity() {

        when(preInvoiceItemRepository.findById(1))
                .thenReturn(Optional.of(preInvoiceItem));

        preInvoiceItemService.deletePreInvoiceItem(1);

        verify(preInvoiceItemRepository).delete(preInvoiceItem);
    }

    @Test
    void deletePreInvoiceItem_WhenMissing_ShouldThrowException() {

        when(preInvoiceItemRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceItemService.deletePreInvoiceItem(1));

        assertEquals(
                "Cannot delete. PreInvoice item not found with id: 1",
                exception.getMessage()
        );

        verify(preInvoiceItemRepository, never())
                .delete(any());
    }
}
