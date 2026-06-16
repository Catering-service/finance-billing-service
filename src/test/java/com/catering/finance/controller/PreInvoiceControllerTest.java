package com.catering.finance.controller;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.service.PreInvoiceService;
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

@WebMvcTest(PreInvoiceController.class)
class PreInvoiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PreInvoiceService preInvoiceService;

    @Test
    void getAll_ShouldReturnPage() throws Exception {

        // GIVEN
        PreInvoiceResponseDTO dto = new PreInvoiceResponseDTO(
                30,
                1,
                "INV-2026-001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );

        Page<PreInvoiceResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(preInvoiceService.getAllPreInvoices(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(30));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        PreInvoiceResponseDTO dto = new PreInvoiceResponseDTO(
                30,
                1,
                "INV-2026-001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );

        when(preInvoiceService.getPreInvoiceById(30))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoices/30"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(30));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(preInvoiceService.getPreInvoiceById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoices/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        PreInvoiceRequestDTO requestDTO = new PreInvoiceRequestDTO(
                1,
                "INV-2026-001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );

        PreInvoiceResponseDTO responseDTO = new PreInvoiceResponseDTO(
                30,
                1,
                "INV-2026-001",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        );

        when(preInvoiceService.createPreInvoice(
                any(PreInvoiceRequestDTO.class),
                eq("email@gmail.com")
        )).thenReturn(responseDTO);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "email@gmail.com",
                        null
                );

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/preinvoices")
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
        PreInvoiceRequestDTO requestDTO = new PreInvoiceRequestDTO(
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

        PreInvoiceResponseDTO responseDTO = new PreInvoiceResponseDTO(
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

        when(preInvoiceService.updatePreInvoice(any(Integer.class),
                any(PreInvoiceRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/preinvoices/30")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.preInvoiceNumber")
                        .value("PRE-5001"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/preinvoices/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Pre-invoice not found"))
                .when(preInvoiceService)
                .deletePreInvoice(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/preinvoices/99"))
                .andExpect(status().isNotFound());
    }
}
