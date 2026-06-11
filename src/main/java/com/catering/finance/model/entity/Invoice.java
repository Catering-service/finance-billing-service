package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")


public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Event ID is required")
    private Long eventId;

    private String eventName;

    @NotNull
    @Email
    @Size(max = 100)
    @NotNull(message = "User e-mail cannot be null")
    private String userEmail;

    @OneToOne
    @JoinColumn(name = "pre_invoice_id")
    private PreInvoice preInvoice;

    @NotBlank(message = "Invoice number cannot be blank")
    @Size(max = 50, message = "Invoice number must be less than 50 characters")
    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    @NotNull(message = "Issue date cannot be null")
    @Column(nullable = false)
    private LocalDateTime issueDate;

    @NotNull(message = "Payment due cannot be null")
    @Future(message = "Payment due must be in the future")
    @Column(nullable = false)
    private LocalDateTime paymentDue;

    @AssertTrue(message = "Payment due must be after issue date")
    public boolean isPaymentDueValid() {
        if (issueDate == null || paymentDue == null) return true;
        return paymentDue.isAfter(issueDate);
    }

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "PENDING|PAID|CANCELLED", message = "Invalid status")
    private String status;

    private LocalDateTime paidAt;

    // No-arg constructor

    public Invoice(){

    }

    // All-arg constructor

    public Invoice(String invoiceNumber, Long eventId, String userEmail, String eventName, PreInvoice preInvoice, LocalDateTime issueDate, LocalDateTime paymentDue,
                   BigDecimal amount, String status, LocalDateTime paidAt){
        this.invoiceNumber = invoiceNumber;
        this.eventId = eventId;
        this.userEmail = userEmail;
        this.eventName = eventName;
        this.preInvoice = preInvoice;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
        this.status = status;
        this.paidAt = paidAt;
    }

    public Invoice(String invoiceNumber, Long eventId, String userEmail, String eventName, PreInvoice preInvoice, LocalDateTime issueDate, LocalDateTime paymentDue,
                   BigDecimal amount, String status){
        this.invoiceNumber = invoiceNumber;
        this.eventId = eventId;
        this.userEmail = userEmail;
        this.eventName = eventName;
        this.preInvoice = preInvoice;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
        this.status = status;
    }

    // Get

    public Integer getId() {
        return id;
    }

    public Long getEventId() {
        return eventId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getEventName() {
        return eventName;
    }

    public PreInvoice getPreInvoice() {
        return preInvoice;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public LocalDateTime getPaymentDue() {
        return paymentDue;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    // Set

    public void setId(Integer id) {
        this.id = id;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setPreInvoice(PreInvoice preInvoice) {
        this.preInvoice = preInvoice;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }

    public void setPaymentDue(LocalDateTime paymentDue) {
        this.paymentDue = paymentDue;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    // Equals
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Invoice that)) return false;
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
