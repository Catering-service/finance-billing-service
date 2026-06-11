package com.catering.finance.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InvoiceResponseDTO {

    private Long id;

    private Long eventId;

    private String userEmail;

    private String eventName;

    private String preInvoiceNumber;

    private String invoiceNumber;

    private LocalDateTime issueDate;

    private LocalDateTime paymentDue;

    private BigDecimal amount;

    private String status;

    private LocalDateTime paidAt;


    public InvoiceResponseDTO() {}

    public InvoiceResponseDTO(Long id, Long eventId, String eventName,
                              String preInvoiceNumber, String invoiceNumber,
                              LocalDateTime issueDate, LocalDateTime paymentDue,
                              BigDecimal amount, String status, LocalDateTime paidAt) {
        this.id = id;
        this.eventId = eventId;
        this.eventName = eventName;
        this.preInvoiceNumber = preInvoiceNumber;
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
        this.status = status;
        this.paidAt = paidAt;
    }

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    public String getEventName() { return eventName; }

    public String getPreInvoiceNumber() { return preInvoiceNumber; }

    public String getInvoiceNumber() { return invoiceNumber; }

    public LocalDateTime getIssueDate() { return issueDate; }

    public LocalDateTime getPaymentDue() { return paymentDue; }

    public BigDecimal getAmount() { return amount; }

    public String getStatus() { return status; }

    public LocalDateTime getPaidAt() { return paidAt; }



    public void setId(Long id) { this.id = id; }

    public void setEventId(Long eventId) { this.eventId = eventId; }

    public void setEventName(String eventName) { this.eventName = eventName; }

    public void setPreInvoiceNumber(String preInvoiceNumber) { this.preInvoiceNumber = preInvoiceNumber; }

    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public void setIssueDate(LocalDateTime issueDate) { this.issueDate = issueDate; }

    public void setPaymentDue(LocalDateTime paymentDue) { this.paymentDue = paymentDue; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public void setStatus(String status) { this.status = status; }

    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}
