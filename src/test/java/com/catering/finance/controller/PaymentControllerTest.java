package com.catering.finance.controller;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import com.catering.finance.service.PaymentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PaymentService paymentService;

    @MockitoBean
    private PaymentRepository paymentRepository;

    @MockitoBean
    private PaymentTypeRepository paymentTypeRepository;

    @MockitoBean
    private PreInvoiceRepository preInvoiceRepository;

    @Test
    void getAll_ShouldReturnList() throws Exception {

        // GIVEN
        PaymentResponseDTO dto = new PaymentResponseDTO(
                40,
                new PreInvoice(),
                new PaymentType(),
                "Executor 1",
                LocalDateTime.now().minusDays(20),
                new BigDecimal("100000.00"),
                new Invoice()
        );

        Page<PaymentResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(paymentService.getAllPayments(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/payments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(40));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        PaymentResponseDTO dto = new PaymentResponseDTO(
                40,
                new PreInvoice(),
                new PaymentType(),
                "Executor 1",
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                new Invoice()
        );

        when(paymentService.getPaymentById(40))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/payments/40"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(paymentService.getPaymentById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/payments/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        PaymentRequestDTO requestDTO = new PaymentRequestDTO(
                1,
                1,
                "email@gmail.com",
                1L,
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                1
        );

        PaymentResponseDTO responseDTO = new PaymentResponseDTO(
                40,
                new PreInvoice(),
                new PaymentType(),
                "Executor 1",
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                new Invoice()
        );

        when(paymentService.createPayment(any(PaymentRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/payments")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void update_ShouldReturnOk() throws Exception {

        // GIVEN
        PaymentRequestDTO requestDTO = new PaymentRequestDTO(
                1,
                1,
                "email@gmail.com",
                1L,
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                1
        );

        PaymentResponseDTO responseDTO = new PaymentResponseDTO(
                40,
                new PreInvoice(),
                new PaymentType(),
                "Executor 1",
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                new Invoice()
        );

        when(paymentService.updatePayment(any(Integer.class),
                any(PaymentRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/payments/40")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentExecutor")
                        .value("Executor 1"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/payments/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Payment not found"))
                .when(paymentService)
                .deletePayment(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/payments/99"))
                .andExpect(status().isNotFound());
    }
}