package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentRequestDTO {

    @NotNull
    private Integer preInvoiceId;

    @NotNull
    private Integer paymentTypeId;

    @NotBlank
    @Size(max = 100)
    private String paymentExecutor;

    @NotNull
    @PastOrPresent(message = "Payment date cannot be in the future")
    private LocalDateTime date;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal price;

    @NotNull
    private Boolean paid;

    private Integer invoiceId;


    // get & set

    public Integer getPreInvoiceId(){
        return preInvoiceId;
    }

    public Integer getPaymentTypeId() {
        return paymentTypeId;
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

    public Integer getInvoiceId() {
        return invoiceId;
    }


    public void setPreInvoiceId(Integer preInvoiceId) {
        this.preInvoiceId = preInvoiceId;
    }

    public void setPaymentTypeId(Integer paymentTypeId) {
        this.paymentTypeId = paymentTypeId;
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

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }
}
