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

    @OneToOne
    @JoinColumn(name = "pre_invoice_id")
    private PreInvoice preInvoice;

    @NotNull(message = "Payment type is required")
    @ManyToOne
    @JoinColumn(name = "payment_type_id", nullable = false)
    private PaymentType paymentType;

    @Email
    @Size(max = 100)
    @Column(name = "user_email")
    private String userEmail;

    @NotNull(message = "Event ID is required")
    @Column(name = "event_id")
    private Long eventId;

    @NotNull(message = "Payment date is required")
    @PastOrPresent(message = "Payment date cannot be in the future")
    private LocalDateTime date;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal price;

    @OneToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    // No-args constructor

    public Payment() {
    }

    // All-args constructor

    public Payment(PreInvoice preInvoice, PaymentType paymentType,
                   String userEmail, Long eventId, LocalDateTime date,
                   BigDecimal price, Invoice invoice) {
        this.preInvoice = preInvoice;
        this.paymentType = paymentType;
        this.userEmail = userEmail;
        this.eventId = eventId;
        this.date = date;
        this.price = price;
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

    public String getUserEmail() {
        return userEmail;
    }

    public Long getEventId() {
        return eventId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public BigDecimal getPrice() {
        return price;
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

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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
