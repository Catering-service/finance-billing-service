package com.catering.finance.service;


import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.InvoiceMapper;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.InvoiceRepository;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InvoiceServiceTest {

    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private InvoiceMapper invoiceMapper;

    @InjectMocks
    private InvoiceService invoiceService;

    private Invoice invoice;
    private PreInvoice preInvoice;
    private InvoiceRequestDTO requestDTO;
    private InvoiceResponseDTO responseDTO;


    @BeforeEach
    void setUp() {

        LocalDateTime issueDate = LocalDateTime.now().plusDays(1);
        LocalDateTime paymentDue = LocalDateTime.now().plusDays(10);
        LocalDateTime validUntil = LocalDateTime.now().plusDays(10);

        preInvoice = new PreInvoice();
        preInvoice.setId(1);
        preInvoice.setPreInvoiceNumber("PRE-5001");
        preInvoice.setIssueDate(issueDate);
        preInvoice.setValidUntil(validUntil);

        invoice = new Invoice();
        invoice.setId(1);
        invoice.setEventId(1L);
        invoice.setPreInvoice(preInvoice);
        invoice.setInvoiceNumber("INV-2026-001");
        invoice.setIssueDate(issueDate);
        invoice.setPaymentDue(paymentDue);

        requestDTO = new InvoiceRequestDTO(
                "INV-2026-001",
                5L,
                "N/A",
                5L,
                issueDate,
                paymentDue,
                new BigDecimal("1000.00")
        );

        responseDTO = new InvoiceResponseDTO(
                30L,
                10L,
                "Event name",
                "Pre_inv_number",
                "INV-2026-001",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1000.00"),
                "PAID",
                LocalDateTime.now().plusDays(15)
        );
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        Invoice invoice2 = new Invoice();
        invoice2.setId(2);

        List<Invoice> invoices = List.of(invoice, invoice2);

        when(invoiceRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(invoices));

        when(invoiceMapper.toResponseDTO(invoice))
                .thenReturn(responseDTO);

        when(invoiceMapper.toResponseDTO(invoice2))
                .thenReturn(new InvoiceResponseDTO(
                        31L,
                        10L,
                        "Event name",
                        "Pre_inv_number",
                        "INV-2026-001",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10),
                        new BigDecimal("1000.00"),
                        "PAID",
                        LocalDateTime.now().plusDays(15)
                ));

        // WHEN
        Page<InvoiceResponseDTO> result =
                invoiceService.getAllInvoices(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(invoiceRepository).findAll(any(Pageable.class));
    }

    @Test
    void getById_ShouldReturnInvoiceDTO() {

        // GIVEN
        when(invoiceRepository.findById(1))
                .thenReturn(Optional.of(invoice));

        when(invoiceMapper.toResponseDTO(invoice))
                .thenReturn(responseDTO);

        // WHEN
        InvoiceResponseDTO result = invoiceService.getInvoiceById(1);

        // THEN
        assertNotNull(result);
        assertEquals("INV-2026-001", result.getInvoiceNumber());

        verify(invoiceRepository, times(1)).findById(1);
    }

    @Test
    void getById_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(invoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> invoiceService.getInvoiceById(1));

        assertEquals(
                "Invoice not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void create_ShouldReturnSavedInvoiceDTO() {

        // GIVEN
        when(invoiceMapper.toEntity(any(InvoiceRequestDTO.class)))
                .thenReturn(invoice);

        when(invoiceRepository.save(any(Invoice.class)))
                .thenReturn(invoice);

        when(invoiceMapper.toResponseDTO(any(Invoice.class)))
                .thenReturn(responseDTO);

        // WHEN
        InvoiceResponseDTO result =
                invoiceService.createInvoice(requestDTO);

        // THEN
        assertNotNull(result);
        assertEquals("INV-2026-001", result.getInvoiceNumber());

        verify(invoiceRepository).save(any(Invoice.class));
    }

    @Test
    void update_ShouldReturnUpdatedDTO() {

        // GIVEN
        when(invoiceRepository.findById(1))
                .thenReturn(Optional.of(invoice));

        when(invoiceMapper.toResponseDTO(any(Invoice.class)))
                .thenReturn(responseDTO);

        // WHEN
        InvoiceResponseDTO result =
                invoiceService.updateInvoice(1, requestDTO);

        // THEN
        assertNotNull(result);

        verify(invoiceRepository).findById(1);
        verify(invoiceMapper).updateEntityFromDto(requestDTO, invoice);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(invoiceRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> invoiceService.updateInvoice(99, requestDTO));

        assertEquals(
                "Cannot update. Invoice not found with id: 99",
                exception.getMessage()
        );

        verify(invoiceMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void delete_ShouldCallDelete() {

        // GIVEN
        when(invoiceRepository.findById(1))
                .thenReturn(Optional.of(invoice));

        doNothing().when(invoiceRepository).delete(invoice);

        // WHEN
        invoiceService.deleteInvoice(1);

        // THEN
        verify(invoiceRepository, times(1))
                .delete(invoice);
    }

    @Test
    void delete_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(invoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(ResourceNotFoundException.class,
                () -> invoiceService.deleteInvoice(1));

        verify(invoiceRepository, never())
                .delete(any(Invoice.class));
    }
}