package com.catering.finance.controller;


import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.service.InvoiceService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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

@WebMvcTest(InvoiceController.class)
class InvoiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private InvoiceService invoiceService;

    @Test
    void getAll_ShouldReturnPage() throws Exception {

        // GIVEN
        InvoiceResponseDTO dto = new InvoiceResponseDTO(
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

        Page<InvoiceResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(invoiceService.getAllInvoices(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/invoices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(30));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        InvoiceResponseDTO dto = new InvoiceResponseDTO(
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

        when(invoiceService.getInvoiceById(30))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/invoices/30"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(30));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(invoiceService.getInvoiceById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/invoices/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        InvoiceRequestDTO requestDTO = new InvoiceRequestDTO(
                "INV-001",
                5L,
                "N/A",
                5L,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1000.00")
        );

        InvoiceResponseDTO responseDTO = new InvoiceResponseDTO(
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

        when(invoiceService.createInvoice(
                any(InvoiceRequestDTO.class),
                eq("email@gmail.com")
        )).thenReturn(responseDTO);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "email@gmail.com",
                        null
                );

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/invoices")
                                .principal(authentication)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(30));
    }

    @Test
    void update_ShouldReturnOk() throws Exception {

        // GIVEN
        InvoiceRequestDTO requestDTO = new InvoiceRequestDTO(
                "INV-001",
                5L,
                "N/A",
                5L,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1000.00")
        );

        InvoiceResponseDTO responseDTO = new InvoiceResponseDTO(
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

        when(invoiceService.updateInvoice(any(Integer.class),
                any(InvoiceRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/invoices/30")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.invoiceNumber")
                        .value("INV-2026-001"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/invoices/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Invoice not found"))
                .when(invoiceService)
                .deleteInvoice(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/invoices/99"))
                .andExpect(status().isNotFound());
    }
}