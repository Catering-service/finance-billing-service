package com.catering.finance.controller;

import com.catering.finance.model.dto.InvoiceRequestDTO;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.service.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService){
        this.invoiceService = invoiceService;
    }

    // GET ALL
    @GetMapping
    public List<InvoiceResponseDTO> getAll(){
        return invoiceService.getAllInvoices();
    }


    // GET BY ID
    @GetMapping("/{id}")
    public InvoiceResponseDTO getById(@PathVariable Integer id){
        return invoiceService.getInvoiceById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvoiceResponseDTO create(@Valid @RequestBody InvoiceRequestDTO dto){
        return invoiceService.createInvoice(dto);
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
