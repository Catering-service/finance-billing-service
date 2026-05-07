package com.catering.finance.model.dto;

import java.time.LocalDateTime;

public class InvoiceResponseDTO {

    private Integer id;
    private String invoiceNumber;
    private LocalDateTime issueDate;
    private LocalDateTime paymentDue;

    public InvoiceResponseDTO(){}

    public InvoiceResponseDTO(Integer id, String invoiceNumber, LocalDateTime issueDate, LocalDateTime paymentDue){
        this.id = id;
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
    }

    // get & set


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
}
