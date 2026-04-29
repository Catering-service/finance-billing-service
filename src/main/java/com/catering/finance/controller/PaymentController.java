package com.catering.finance.controller;

import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    // GET ALL
    @GetMapping
    public List<PaymentResponseDTO> getAll(){
        return paymentService.getAllPayments();
    }


    // GET BY ID
    @GetMapping("/{id}")
    public PaymentResponseDTO getById(@PathVariable Integer id){
        return paymentService.getPaymentById(id);
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponseDTO create(@Valid @RequestBody PaymentRequestDTO dto){
        return paymentService.createPayment(dto);
    }

    // UPDATE
    @PutMapping("/{id}")
    public PaymentResponseDTO update(@PathVariable Integer id,
                                     @Valid @RequestBody PaymentRequestDTO dto){
        return paymentService.updatePayment(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        paymentService.deletePayment(id);
    }

}
