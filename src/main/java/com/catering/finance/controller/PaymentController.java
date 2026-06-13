package com.catering.finance.controller;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/payments", "/api/admin/payments"})
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    // GET ALL WITH PAGINATION
    @GetMapping
    public Page<PaymentResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {

        return paymentService.getAllPayments(
                page,
                size,
                sortBy,
                direction
        );
    }


    // GET BY ID
    @GetMapping("/{id}")
    public PaymentResponseDTO getById(@PathVariable Integer id){
        return paymentService.getPaymentById(id);
    }

    // GET BY EVENT ID
    @GetMapping("/by-event/{eventId}")
    public List<PaymentResponseDTO> getByEventId(@PathVariable Long eventId) {
        return paymentService.getPaymentsByEventId(eventId);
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
