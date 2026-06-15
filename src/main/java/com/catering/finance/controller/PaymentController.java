package com.catering.finance.controller;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.stripe.exception.StripeException;
import com.catering.finance.model.dto.PaymentRequestDTO;
import com.catering.finance.model.dto.PaymentResponseDTO;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.repository.PreInvoiceRepository;
import com.catering.finance.service.PaymentService;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping({"/api/payments", "/api/admin/payments"})
public class PaymentController {

    private final PaymentService paymentService;

    private final PaymentRepository paymentRepository;

    private final PaymentTypeRepository paymentTypeRepository;

    private final PreInvoiceRepository preInvoiceRepository;

    public PaymentController(PaymentService paymentService, PaymentRepository paymentRepository,
                             PaymentTypeRepository paymentTypeRepository, PreInvoiceRepository preInvoiceRepository){
        this.paymentService = paymentService;
        this.paymentRepository = paymentRepository;
        this.paymentTypeRepository = paymentTypeRepository;
        this.preInvoiceRepository = preInvoiceRepository;
    }

    @PostMapping("/create-payment-intent")
    public Map<String, String> createPaymentIntent(@RequestBody Map<String, Object> body) throws StripeException {
        double amount = Double.parseDouble(body.get("amount").toString());
        long amountInCents = Math.round(amount * 100);

        PaymentIntentCreateParams.Builder paramsBuilder = PaymentIntentCreateParams.builder()
                .setAmount(amountInCents)
                .setCurrency("eur")
                .putMetadata("eventId", body.get("eventId").toString())
                .putMetadata("paymentTypeId", body.get("paymentTypeId").toString());

        if (body.get("preInvoiceId") != null) {
            paramsBuilder.putMetadata("preInvoiceId", body.get("preInvoiceId").toString());
        }

        PaymentIntent intent = PaymentIntent.create(paramsBuilder.build());
        return Map.of("clientSecret", intent.getClientSecret());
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
