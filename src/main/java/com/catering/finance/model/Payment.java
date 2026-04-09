package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "payments")

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "pre_invoice_id")
    private PreInvoice preInvoice;

    @ManyToOne
    @JoinColumn(name = "payment_type_id")
    private PaymentType paymentType;

    private String paymentExecutor;
    private LocalDateTime date;
    private BigDecimal price;
    private Boolean paid;

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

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
        return id!=null && id.equals(that.id) && preInvoice==that.preInvoice && paymentType.equals(that.paymentType) &&
                !Objects.equals(paymentExecutor, that.paymentExecutor) && date.equals(that.date) && !Objects.equals(price, that.price) &&
                paid.equals(that.paid) && invoice.equals(that.invoice);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
