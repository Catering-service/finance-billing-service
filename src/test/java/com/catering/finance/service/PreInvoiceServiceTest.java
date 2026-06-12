package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PreInvoiceMapper;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.PreInvoiceRepository;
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
public class PreInvoiceServiceTest {

    @Mock
    private PreInvoiceRepository preInvoiceRepository;

    @Mock
    private PreInvoiceMapper preInvoiceMapper;

    @InjectMocks
    private PreInvoiceService preInvoiceService;

    private PreInvoice preInvoice;
    private PreInvoiceRequestDTO requestDTO;
    private PreInvoiceResponseDTO responseDTO;


    @BeforeEach
    void setUp() {

        LocalDateTime issueDate = LocalDateTime.now().plusDays(1);
        LocalDateTime validUntil = LocalDateTime.now().plusDays(10);

        preInvoice = new PreInvoice();
        preInvoice.setId(1);
        preInvoice.setPreInvoiceNumber("PRE-5001");
        preInvoice.setIssueDate(issueDate);
        preInvoice.setValidUntil(validUntil);

        requestDTO = new PreInvoiceRequestDTO(
                1,
                "PRE-5001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );

        responseDTO = new PreInvoiceResponseDTO(
                30,
                1,
                "PRE-5001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        PreInvoice preInvoice2 = new PreInvoice();
        preInvoice2.setId(2);

        List<PreInvoice> preInvoices = List.of(preInvoice, preInvoice2);

        when(preInvoiceRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(preInvoices));

        when(preInvoiceMapper.toResponseDTO(preInvoice))
                .thenReturn(responseDTO);

        when(preInvoiceMapper.toResponseDTO(preInvoice2))
                .thenReturn(new PreInvoiceResponseDTO(
                        31,
                        1,
                        "PRE-5001",
                        "Event 1",
                        "Client 1",
                        "Client Address 1",
                        LocalDateTime.now().plusDays(20),
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10),
                        new BigDecimal("100000"),
                        "PENDING"
                ));

        // WHEN
        Page<PreInvoiceResponseDTO> result =
                preInvoiceService.getAllPreInvoices(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(preInvoiceRepository).findAll(any(Pageable.class));
    }

    @Test
    void getById_ShouldReturnInvoiceDTO() {

        // GIVEN
        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.of(preInvoice));

        when(preInvoiceMapper.toResponseDTO(preInvoice))
                .thenReturn(responseDTO);

        // WHEN
        PreInvoiceResponseDTO result = preInvoiceService.getPreInvoiceById(1);

        // THEN
        assertNotNull(result);
        assertEquals("PRE-5001", result.getPreInvoiceNumber());

        verify(preInvoiceRepository, times(1)).findById(1);
    }

    @Test
    void getById_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceService.getPreInvoiceById(1));

        assertEquals(
                "PreInvoice not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void create_ShouldReturnSavedInvoiceDTO() {

        // GIVEN
        when(preInvoiceMapper.toEntity(any(PreInvoiceRequestDTO.class)))
                .thenReturn(preInvoice);

        when(preInvoiceRepository.save(any(PreInvoice.class)))
                .thenReturn(preInvoice);

        when(preInvoiceMapper.toResponseDTO(any(PreInvoice.class)))
                .thenReturn(responseDTO);

        // WHEN
        PreInvoiceResponseDTO result =
                preInvoiceService.createPreInvoice(requestDTO, "email@gmail.com");

        // THEN
        assertNotNull(result);
        assertEquals("PRE-5001", result.getPreInvoiceNumber());

        verify(preInvoiceRepository).save(any(PreInvoice.class));
    }

    @Test
    void update_ShouldReturnUpdatedDTO() {

        // GIVEN
        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.of(preInvoice));

        when(preInvoiceRepository.save(any(PreInvoice.class)))
                .thenReturn(preInvoice);

        when(preInvoiceMapper.toResponseDTO(any(PreInvoice.class)))
                .thenReturn(responseDTO);

        // WHEN
        PreInvoiceResponseDTO result =
                preInvoiceService.updatePreInvoice(1, requestDTO);

        // THEN
        assertNotNull(result);

        verify(preInvoiceRepository).findById(1);
        verify(preInvoiceMapper).updateEntityFromDto(requestDTO, preInvoice);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(preInvoiceRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> preInvoiceService.updatePreInvoice(99, requestDTO));

        assertEquals(
                "Cannot update. PreInvoice not found with id: 99",
                exception.getMessage()
        );

        verify(preInvoiceMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void delete_ShouldCallDelete() {

        // GIVEN
        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.of(preInvoice));

        doNothing().when(preInvoiceRepository).delete(preInvoice);

        // WHEN
        preInvoiceService.deletePreInvoice(1);

        // THEN
        verify(preInvoiceRepository, times(1))
                .delete(preInvoice);
    }

    @Test
    void delete_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(ResourceNotFoundException.class,
                () -> preInvoiceService.deletePreInvoice(1));

        verify(preInvoiceRepository, never())
                .delete(any(PreInvoice.class));
    }
}
