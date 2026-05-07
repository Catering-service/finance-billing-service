package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
public class InvoiceRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String invoiceNumber;

    @NotNull
    @FutureOrPresent
    private LocalDateTime issueDate;

    @NotNull
    @Future
    private LocalDateTime paymentDue;

    public InvoiceRequestDTO(){}

    public InvoiceRequestDTO(String invoiceNumber, LocalDateTime issueDate, LocalDateTime paymentDue){
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
    }


    // get & set


    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public LocalDateTime getPaymentDue() {
        return paymentDue;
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
}
