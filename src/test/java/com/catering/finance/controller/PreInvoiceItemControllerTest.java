package com.catering.finance.controller;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.service.PreInvoiceItemService;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PreInvoiceItemController.class)
public class PreInvoiceItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PreInvoiceItemService preInvoiceItemService;

    @Test
    void getAll_ShouldReturnList() throws Exception {

        // GIVEN
        PreInvoiceItemResponseDTO dto = new PreInvoiceItemResponseDTO(
                40,
                new PreInvoice(),
                "Description",
                new ItemType(),
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        Page<PreInvoiceItemResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(preInvoiceItemService.getAllPreInvoiceItems(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoiceitems"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(40));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        PreInvoiceItemResponseDTO dto = new PreInvoiceItemResponseDTO(
                40,
                new PreInvoice(),
                "Description",
                new ItemType(),
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        when(preInvoiceItemService.getPreInvoiceItemById(40))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoiceitems/40"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(preInvoiceItemService.getPreInvoiceItemById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/preinvoiceitems/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        PreInvoiceItemRequestDTO requestDTO = new PreInvoiceItemRequestDTO(
                1,
                "Description",
                1,
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        PreInvoiceItemResponseDTO responseDTO = new PreInvoiceItemResponseDTO(
                40,
                new PreInvoice(),
                "Description",
                new ItemType(),
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        when(preInvoiceItemService.createPreInvoiceItem(any(PreInvoiceItemRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/preinvoiceitems")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void update_ShouldReturnOk() throws Exception {

        // GIVEN
        PreInvoiceItemRequestDTO requestDTO = new PreInvoiceItemRequestDTO(
                1,
                "Description",
                1,
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        PreInvoiceItemResponseDTO responseDTO = new PreInvoiceItemResponseDTO(
                40,
                new PreInvoice(),
                "Description",
                new ItemType(),
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        );

        when(preInvoiceItemService.updatePreInvoiceItem(any(Integer.class),
                any(PreInvoiceItemRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/preinvoiceitems/40")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description")
                        .value("Description"))
                .andExpect(jsonPath("$.quantity").
                        value(12));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/preinvoiceitems/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Pre-Invoice item not found"))
                .when(preInvoiceItemService)
                .deletePreInvoiceItem(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/preinvoiceitems/99"))
                .andExpect(status().isNotFound());
    }
}
