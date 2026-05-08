package com.catering.finance.model.dto;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.validation.constraints.*;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponseDTO {

    private Integer id;

    private PreInvoice preInvoice;

    private PaymentType paymentType;

    private String paymentExecutor;

    private LocalDateTime date;

    private BigDecimal price;

    private Boolean paid;

    private Invoice invoice;

    public PaymentResponseDTO(){}

    public PaymentResponseDTO(Integer id, PreInvoice preInvoice, PaymentType paymentType, String paymentE,
                              LocalDateTime date, BigDecimal price, Boolean paid, Invoice invoice){
        this.id = id;
        this.preInvoice = preInvoice;
        this.paymentType = paymentType;
        this.paymentExecutor = paymentE;
        this.date = date;
        this.price = price;
        this.paid = paid;
        this.invoice = invoice;

    }

    // get & set


    public Integer getId() {
        return id;
    }

    public PreInvoice getPreInvoice(){
        return preInvoice;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public String getPaymentExecutor() {
        return paymentExecutor;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Boolean getPaid() {
        return paid;
    }

    public Invoice getInvoice() {
        return invoice;
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public void setPreInvoice(PreInvoice preInvoice) {
        this.preInvoice = preInvoice;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public void setPaymentExecutor(String paymentExecutor) {
        this.paymentExecutor = paymentExecutor;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
}
