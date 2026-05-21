package com.catering.finance.controller;

import com.catering.finance.model.dto.ItemTypeRequestDTO;
import com.catering.finance.model.dto.ItemTypeResponseDTO;
import com.catering.finance.service.ItemTypeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/item_type", "/api/admin/item_type"})
public class ItemTypeController {

    private final ItemTypeService itemTypeService;

    public ItemTypeController(ItemTypeService itemTypeService){
        this.itemTypeService = itemTypeService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<ItemTypeResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return itemTypeService.getAllItemTypes(
                page,
                size,
                sortBy,
                direction
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ItemTypeResponseDTO getById(@PathVariable Integer id){
        return itemTypeService.getItemTypeById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemTypeResponseDTO create(@Valid @RequestBody ItemTypeRequestDTO dto){
        return itemTypeService.createItemType(dto);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ItemTypeResponseDTO update(@PathVariable Integer id,
                                     @Valid @RequestBody ItemTypeRequestDTO dto){
        return itemTypeService.updateItemType(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        itemTypeService.deleteItemType(id);
    }
}
