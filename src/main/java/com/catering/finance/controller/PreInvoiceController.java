package com.catering.finance.controller;

import com.catering.finance.model.dto.PreInvoiceRequestDTO;
import com.catering.finance.model.dto.PreInvoiceResponseDTO;
import com.catering.finance.service.PreInvoiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/preinvoices")
public class PreInvoiceController {

    private final PreInvoiceService preInvoiceService;

    public PreInvoiceController(PreInvoiceService preInvoiceService){
        this.preInvoiceService = preInvoiceService;
    }

    // GET ALL
    @GetMapping
    public List<PreInvoiceResponseDTO> getAll(){
        return preInvoiceService.getAllPreInvoices();
    }


    // GET BY ID
    @GetMapping("/{id}")
    public PreInvoiceResponseDTO getById(@PathVariable Integer id){
        return preInvoiceService.getPreInvoiceById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PreInvoiceResponseDTO create(@Valid @RequestBody PreInvoiceRequestDTO dto){
        return preInvoiceService.createPreInvoice(dto);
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
