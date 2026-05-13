package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PaymentMapper;
import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.InvoiceRepository;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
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

public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private PreInvoiceRepository preInvoiceRepository;

    @Mock
    private PaymentTypeRepository paymentTypeRepository;

    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private PaymentMapper paymentMapper;

    @InjectMocks
    private PaymentService paymentService;

    private Payment payment;
    private PaymentRequestDTO requestDTO;
    private PaymentResponseDTO responseDTO;

    private PreInvoice preInvoice;
    private PaymentType paymentType;
    private Invoice invoice;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);

        preInvoice = new PreInvoice();
        preInvoice.setId(1);

        paymentType = new PaymentType();
        paymentType.setId(1);

        invoice = new Invoice();
        invoice.setId(1);

        payment = new Payment();
        payment.setId(1);
        payment.setPreInvoice(preInvoice);
        payment.setPaymentType(paymentType);
        payment.setInvoice(invoice);
        payment.setPaymentExecutor("Executor 1");
        payment.setPrice(new BigDecimal("1000.00"));
        payment.setPaid(true);
        payment.setDate(LocalDateTime.now());

        requestDTO = new PaymentRequestDTO(
                1,
                1,
                "Executor 1",
                LocalDateTime.now(),
                new BigDecimal("1000.00"),
                true,
                1
        );

        responseDTO = new PaymentResponseDTO(
                1,
                preInvoice,
                paymentType,
                "Executor 1",
                LocalDateTime.now(),
                new BigDecimal("1000.00"),
                true,
                invoice
        );
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        Payment payment2 = new Payment();
        payment2.setId(2);

        List<Payment> payments = List.of(payment, payment2);

        when(paymentRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(payments));

        when(paymentMapper.toResponseDTO(payment))
                .thenReturn(responseDTO);

        when(paymentMapper.toResponseDTO(payment2))
                .thenReturn(new PaymentResponseDTO(
                        3,
                        preInvoice,
                        paymentType,
                        "Executor 1",
                        LocalDateTime.now(),
                        new BigDecimal("1000.00"),
                        true,
                        invoice
                ));

        // WHEN
        Page<PaymentResponseDTO> result =
                paymentService.getAllPayments(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(paymentRepository).findAll(any(Pageable.class));
    }

    @Test
    void getPaymentById_ShouldReturnDTO() {

        when(paymentRepository.findById(1))
                .thenReturn(Optional.of(payment));

        when(paymentMapper.toResponseDTO(payment))
                .thenReturn(responseDTO);

        PaymentResponseDTO result = paymentService.getPaymentById(1);

        assertNotNull(result);

        verify(paymentRepository).findById(1);
        verify(paymentMapper).toResponseDTO(payment);
    }

    @Test
    void getPaymentById_WhenMissing_ShouldThrowException() {

        when(paymentRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentService.getPaymentById(1));

        assertEquals(
                "Payment not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void createPayment_ShouldCreateAndReturnDTO() {

        when(paymentMapper.toEntity(requestDTO))
                .thenReturn(payment);

        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.of(preInvoice));

        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.of(paymentType));

        when(invoiceRepository.findById(1))
                .thenReturn(Optional.of(invoice));

        when(paymentRepository.save(payment))
                .thenReturn(payment);

        when(paymentMapper.toResponseDTO(payment))
                .thenReturn(responseDTO);

        PaymentResponseDTO result =
                paymentService.createPayment(requestDTO);

        assertNotNull(result);

        assertEquals(preInvoice, payment.getPreInvoice());
        assertEquals(paymentType, payment.getPaymentType());
        assertEquals(invoice, payment.getInvoice());

        verify(paymentRepository).save(payment);
    }

    @Test
    void createPayment_WhenPreInvoiceMissing_ShouldThrowException() {

        when(paymentMapper.toEntity(requestDTO))
                .thenReturn(payment);

        when(preInvoiceRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentService.createPayment(requestDTO));

        assertEquals("PreInvoice not found", exception.getMessage());

        verify(paymentRepository, never()).save(any());
    }

    @Test
    void updatePayment_ShouldUpdateEntity() {

        when(paymentRepository.findById(1))
                .thenReturn(Optional.of(payment));

        when(paymentMapper.toResponseDTO(payment))
                .thenReturn(responseDTO);

        PaymentResponseDTO result =
                paymentService.updatePayment(1, requestDTO);

        assertNotNull(result);

        verify(paymentMapper)
                .updateEntityFromDto(requestDTO, payment);

        verify(paymentMapper)
                .toResponseDTO(payment);
    }

    @Test
    void updatePayment_WhenMissing_ShouldThrowException() {

        when(paymentRepository.findById(99))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentService.updatePayment(99, requestDTO));

        assertEquals(
                "Cannot update. Payment not found with id: 99",
                exception.getMessage()
        );

        verify(paymentMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void deletePayment_ShouldDeleteEntity() {

        when(paymentRepository.findById(1))
                .thenReturn(Optional.of(payment));

        paymentService.deletePayment(1);

        verify(paymentRepository).delete(payment);
    }

    @Test
    void deletePayment_WhenMissing_ShouldThrowException() {

        when(paymentRepository.findById(1))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentService.deletePayment(1));

        assertEquals(
                "Cannot delete. Payment not found with id: 1",
                exception.getMessage()
        );

        verify(paymentRepository, never())
                .delete(any());
    }
}
