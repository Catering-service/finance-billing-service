package com.catering.finance.controller;

import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.service.PaymentTypeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment_type")
public class PaymentTypeController {
    private final PaymentTypeService paymentTypeService;

    public PaymentTypeController(PaymentTypeService paymentTypeService){
        this.paymentTypeService = paymentTypeService;
    }

    // GET ALL
    @GetMapping
    public List<PaymentTypeResponseDTO> getAll(){
        return paymentTypeService.getAllPaymentTypes();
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
