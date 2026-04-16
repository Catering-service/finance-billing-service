package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "payments")

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Pre-invoice is required")
    @OneToOne
    @JoinColumn(name = "pre_invoice_id", nullable = false)
    private PreInvoice preInvoice;

    @NotNull(message = "Payment type is required")
    @ManyToOne
    @JoinColumn(name = "payment_type_id", nullable = false)
    private PaymentType paymentType;

    @NotBlank(message = "Payment executor cannot be blank")
    @Size(max = 100, message = "Payment executor must be less than 100 characters")
    private String paymentExecutor;

    @NotNull(message = "Payment date is required")
    @PastOrPresent(message = "Payment date cannot be in the future")
    private LocalDateTime date;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Payment status is required")
    private Boolean paid;

    @OneToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    @AssertTrue(message = "Paid payments must have an invoice")
    public boolean isInvoiceValid() {
        if (paid == null) return true;
        if (paid) {
            return invoice != null;
        }
        return true;
    }

    // No-args constructor

    public Payment() {
    }

    // All-args constrctor

    public Payment(PreInvoice preInvoice, PaymentType paymentType,
                   String paymentExecutor, LocalDateTime date,
                   BigDecimal price, Boolean paid, Invoice invoice) {
        this.preInvoice = preInvoice;
        this.paymentType = paymentType;
        this.paymentExecutor = paymentExecutor;
        this.date = date;
        this.price = price;
        this.paid = paid;
        this.invoice = invoice;
    }


    // Get

    public Integer getId() {
        return id;
    }

    public PreInvoice getPreInvoice() {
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


    // Set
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


    // Equals
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof Payment that)) return false;
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
