package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")


public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Invoice number cannot be blank")
    @Size(max = 50, message = "Invoice number must be less than 50 characters")
    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    @NotNull(message = "Issue date cannot be null")
    @FutureOrPresent(message = "Issue date must be in the present or future")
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

    // No-arg constructor

    public Invoice(){

    }

    // All-arg constructor

    public Invoice(String invoiceNumber, LocalDateTime issueDate, LocalDateTime paymentDue){
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
    }


    // Get

    public Integer getId() {
        return id;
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


    // Set

    public void setId(Integer id) {
        this.id = id;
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
