package com.catering.finance.controller;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.service.PaymentTypeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PaymentTypeController.class)
public class PaymentTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PaymentTypeService paymentTypeService;

    @Test
    void getAll_ShouldReturnPage() throws Exception {

        // GIVEN
        PaymentTypeResponseDTO dto = new PaymentTypeResponseDTO(40, "New payment type");

        Page<PaymentTypeResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(paymentTypeService.getAllPaymentTypes(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/payment_type"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(40));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        PaymentTypeResponseDTO dto = new PaymentTypeResponseDTO(40, "New payment type");

        when(paymentTypeService.getPaymentTypeById(40))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/payment_type/40"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(paymentTypeService.getPaymentTypeById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/payment_type/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        PaymentTypeRequestDTO requestDTO = new PaymentTypeRequestDTO("New payment type");

        PaymentTypeResponseDTO responseDTO = new PaymentTypeResponseDTO(40,"New payment type");

        when(paymentTypeService.createPaymentType(any(PaymentTypeRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/payment_type")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void update_ShouldReturnOk() throws Exception {

        // GIVEN
        PaymentTypeRequestDTO requestDTO = new PaymentTypeRequestDTO("New payment type");

        PaymentTypeResponseDTO responseDTO = new PaymentTypeResponseDTO(40, "New payment type");

        when(paymentTypeService.updatePaymentType(any(Integer.class),
                any(PaymentTypeRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/payment_type/40")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentType")
                        .value("New payment type"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/payment_type/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Payment type not found"))
                .when(paymentTypeService)
                .deletePaymentType(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/payment_type/99"))
                .andExpect(status().isNotFound());
    }
}
