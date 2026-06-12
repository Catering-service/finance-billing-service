package com.catering.finance.controller;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.model.dto.ItemTypeRequestDTO;
import com.catering.finance.model.dto.ItemTypeResponseDTO;
import com.catering.finance.service.ItemTypeService;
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

@WebMvcTest(ItemTypeController.class)
public class ItemTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ItemTypeService itemTypeService;

    @Test
    void getAll_ShouldReturnPage() throws Exception {

        // GIVEN
        ItemTypeResponseDTO dto = new ItemTypeResponseDTO(40, "New item type", new BigDecimal(50), "Catering");

        Page<ItemTypeResponseDTO> page =
                new PageImpl<>(List.of(dto));

        when(itemTypeService.getAllItemTypes(
                anyInt(),
                anyInt(),
                anyString(),
                anyString()
        )).thenReturn(page);

        // WHEN & THEN
        mockMvc.perform(get("/api/item_type"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(40));
    }

    @Test
    void getById_ShouldReturnOk() throws Exception {

        // GIVEN
        ItemTypeResponseDTO dto = new ItemTypeResponseDTO(40, "New item type", new BigDecimal(50), "Catering");

        when(itemTypeService.getItemTypeById(40))
                .thenReturn(dto);

        // WHEN & THEN
        mockMvc.perform(get("/api/item_type/40"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        when(itemTypeService.getItemTypeById(99))
                .thenThrow(new ResourceNotFoundException("Not found"));

        // WHEN & THEN
        mockMvc.perform(get("/api/item_type/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_ShouldReturnCreated() throws Exception {

        // GIVEN
        ItemTypeRequestDTO requestDTO = new ItemTypeRequestDTO("New item type", new BigDecimal(50), "Catering");

        ItemTypeResponseDTO responseDTO = new ItemTypeResponseDTO(40,"New item type", new BigDecimal(50), "Catering");

        when(itemTypeService.createItemType(any(ItemTypeRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        post("/api/item_type")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(40));
    }

    @Test
    void update_ShouldReturnOk() throws Exception {

        // GIVEN
        ItemTypeRequestDTO requestDTO = new ItemTypeRequestDTO("New item type", new BigDecimal(50), "Catering");

        ItemTypeResponseDTO responseDTO = new ItemTypeResponseDTO(40, "New item type", new BigDecimal(50), "Catering");

        when(itemTypeService.updateItemType(any(Integer.class),
                any(ItemTypeRequestDTO.class)))
                .thenReturn(responseDTO);

        // WHEN & THEN
        mockMvc.perform(
                        put("/api/item_type/40")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requestDTO))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("New item type"));
    }

    @Test
    void delete_ShouldReturnNoContent() throws Exception {

        // WHEN & THEN
        mockMvc.perform(delete("/api/item_type/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_WhenNotFound_ShouldReturnNotFound() throws Exception {

        // GIVEN
        doThrow(new ResourceNotFoundException("Item type not found"))
                .when(itemTypeService)
                .deleteItemType(99);

        // WHEN & THEN
        mockMvc.perform(delete("/api/item_type/99"))
                .andExpect(status().isNotFound());
    }
}
