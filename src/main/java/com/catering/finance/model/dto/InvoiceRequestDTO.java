package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class InvoiceRequestDTO {

    @NotNull
    private Long eventId;

    @NotNull
    private Long preInvoiceId;

    @NotBlank
    @Size(max = 50)
    private String invoiceNumber;

    @NotNull
    private LocalDateTime issueDate;

    @NotNull
    @Future
    private LocalDateTime paymentDue;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal amount;


    public InvoiceRequestDTO() {}

    public InvoiceRequestDTO(String invoiceNumber, Long eventId, Long preInvoiceId,
                             LocalDateTime issueDate, LocalDateTime paymentDue,
                             BigDecimal amount) {
        this.eventId = eventId;
        this.preInvoiceId = preInvoiceId;
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
    }

    public Long getEventId() { return eventId; }


    public Long getPreInvoiceId() { return preInvoiceId; }


    public String getInvoiceNumber() { return invoiceNumber; }


    public LocalDateTime getIssueDate() { return issueDate; }

    public LocalDateTime getPaymentDue() { return paymentDue; }

    public BigDecimal getAmount() { return amount; }



    public void setEventId(Long eventId) { this.eventId = eventId; }

    public void setPreInvoiceId(Long preInvoiceId) { this.preInvoiceId = preInvoiceId; }

    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public void setIssueDate(LocalDateTime issueDate) { this.issueDate = issueDate; }

    public void setPaymentDue(LocalDateTime paymentDue) { this.paymentDue = paymentDue; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
