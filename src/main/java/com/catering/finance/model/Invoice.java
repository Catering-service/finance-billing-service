package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")


public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String invoiceNumber;
    private LocalDateTime issueDate;
    private LocalDateTime paymentDue;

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
        return id!= null && id.equals(that.id) && invoiceNumber.equals(that.invoiceNumber)
                && issueDate.equals(that.issueDate) && paymentDue.equals(that.paymentDue);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
