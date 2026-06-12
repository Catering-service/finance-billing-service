package com.catering.finance.controller;

import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.service.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/invoices", "/api/admin/invoices"})
public class InvoiceController {
    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService){
        this.invoiceService = invoiceService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<InvoiceResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return invoiceService.getAllInvoices(
                page,
                size,
                sortBy,
                direction
        );
    }

    // GET MY INVOICES
    @GetMapping("/my")
    public Page<InvoiceResponseDTO> getMyInvoices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction,
            Authentication authentication) {

        String userEmail = authentication.getName();
        return invoiceService.getInvoicesByUser(userEmail, page, size, sortBy, direction);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public InvoiceResponseDTO getById(@PathVariable Integer id){
        return invoiceService.getInvoiceById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvoiceResponseDTO create(
            @Valid @RequestBody InvoiceRequestDTO dto,
            @RequestParam(defaultValue = "false") boolean sendEmail,
            Authentication authentication) {

        String userEmail = authentication.getName();

        if (sendEmail) {
            return invoiceService.createAndSend(dto, userEmail);
        }
        return invoiceService.createInvoice(dto, userEmail);
    }

    // UPDATE
    @PutMapping("/{id}")
    public InvoiceResponseDTO update(@PathVariable Integer id,
                                        @Valid @RequestBody InvoiceRequestDTO dto){
        return invoiceService.updateInvoice(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        invoiceService.deleteInvoice(id);
    }

}
