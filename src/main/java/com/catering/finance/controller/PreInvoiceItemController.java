package com.catering.finance.controller;

import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.dto.PreInvoiceItemRequestDTO;
import com.catering.finance.model.dto.PreInvoiceItemResponseDTO;
import com.catering.finance.service.PreInvoiceItemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/preinvoiceitems", "/api/admin/preinvoiceitems"})
public class PreInvoiceItemController {
    private final PreInvoiceItemService preInvoiceItemService;

    public PreInvoiceItemController(PreInvoiceItemService preInvoiceItemService){
        this.preInvoiceItemService = preInvoiceItemService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<PreInvoiceItemResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return preInvoiceItemService.getAllPreInvoiceItems(
                page,
                size,
                sortBy,
                direction
        );
    }


    // GET BY ID
    @GetMapping("/{id}")
    public PreInvoiceItemResponseDTO getById(@PathVariable Integer id){
        return preInvoiceItemService.getPreInvoiceItemById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PreInvoiceItemResponseDTO create(@Valid @RequestBody PreInvoiceItemRequestDTO dto){
        /// trebaju izmjene
        return preInvoiceItemService.createPreInvoiceItem(dto);
    }

    // UPDATE
    @PutMapping("/{id}")
    public PreInvoiceItemResponseDTO update(@PathVariable Integer id,
                                        @Valid @RequestBody PreInvoiceItemRequestDTO dto){
        return preInvoiceItemService.updatePreInvoiceItem(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        preInvoiceItemService.deletePreInvoiceItem(id);
    }

    // GET BY INVOICE ID
    @GetMapping("/by-preinvoice/{preInvoiceId}")
    public List<PreInvoiceItemResponseDTO> getByPreInvoiceId(@PathVariable Integer preInvoiceId) {
        return preInvoiceItemService.getItemsByPreInvoiceId(preInvoiceId);
    }
}
