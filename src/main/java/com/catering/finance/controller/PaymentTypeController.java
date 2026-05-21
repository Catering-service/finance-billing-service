package com.catering.finance.controller;

import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.service.PaymentTypeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/payment_type", "/api/admin/payment_type"})
public class PaymentTypeController {
    private final PaymentTypeService paymentTypeService;

    public PaymentTypeController(PaymentTypeService paymentTypeService){
        this.paymentTypeService = paymentTypeService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<PaymentTypeResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return paymentTypeService.getAllPaymentTypes(
                page,
                size,
                sortBy,
                direction
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public PaymentTypeResponseDTO getById(@PathVariable Integer id){
        return paymentTypeService.getPaymentTypeById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentTypeResponseDTO create(@Valid @RequestBody PaymentTypeRequestDTO dto){
        return paymentTypeService.createPaymentType(dto);
    }

    // UPDATE
    @PutMapping("/{id}")
    public PaymentTypeResponseDTO update(@PathVariable Integer id,
                                     @Valid @RequestBody PaymentTypeRequestDTO dto){
        return paymentTypeService.updatePaymentType(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        paymentTypeService.deletePaymentType(id);
    }
}
