package com.catering.finance.controller;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.service.PreInvoiceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/preinvoices", "/api/admin/preinvoices"})
public class PreInvoiceController {

    private final PreInvoiceService preInvoiceService;

    public PreInvoiceController(PreInvoiceService preInvoiceService){
        this.preInvoiceService = preInvoiceService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<PreInvoiceResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return preInvoiceService.getAllPreInvoices(
                page,
                size,
                sortBy,
                direction
        );
    }

    @GetMapping("/my")
    public Page<PreInvoiceResponseDTO> getMyInvoices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction,
            Authentication authentication) {

        String userEmail = authentication.getName();
        return preInvoiceService.getPreInvoicesByUser(userEmail, page, size, sortBy, direction);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public PreInvoiceResponseDTO getById(@PathVariable Integer id){
        return preInvoiceService.getPreInvoiceById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PreInvoiceResponseDTO create(@Valid @RequestBody PreInvoiceRequestDTO dto,
                                        Authentication authentication){
        String userEmail = authentication.getName();
        return preInvoiceService.createPreInvoice(dto, userEmail);
    }

    // UPDATE
    @PutMapping("/{id}")
    public PreInvoiceResponseDTO update(@PathVariable Integer id,
                                        @Valid @RequestBody PreInvoiceRequestDTO dto){
        return preInvoiceService.updatePreInvoice(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        preInvoiceService.deletePreInvoice(id);
    }

}
