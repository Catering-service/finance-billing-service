package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class InvoiceRequestDTO {

    @NotNull
    private Long eventId;

    private String eventName;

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

    @Size(max = 100)
    private String companyName;

    @Size(max = 20)
    private String taxId;

    @Size(max = 200)
    private String address;


    public InvoiceRequestDTO() {}

    public InvoiceRequestDTO(String invoiceNumber, Long eventId, String eventName, Long preInvoiceId,
                             LocalDateTime issueDate, LocalDateTime paymentDue,
                             BigDecimal amount) {
        this.eventId = eventId;
        this.preInvoiceId = preInvoiceId;
        this.eventName = eventName;
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
        this.companyName = "companyName";
        this.taxId = "taxId";
        this.address = "address";
    }

    public InvoiceRequestDTO(String invoiceNumber, Long eventId, Long preInvoiceId,
                             LocalDateTime issueDate, LocalDateTime paymentDue,
                             BigDecimal amount, String companyName, String taxId,
                             String address) {
        this.eventId = eventId;
        this.preInvoiceId = preInvoiceId;
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.paymentDue = paymentDue;
        this.amount = amount;
        this.companyName = companyName;
        this.taxId = taxId;
        this.address = address;
    }

    public Long getEventId() { return eventId; }


    public Long getPreInvoiceId() { return preInvoiceId; }

    public String getEventName() {
        return eventName;
    }

    public String getInvoiceNumber() { return invoiceNumber; }


    public LocalDateTime getIssueDate() { return issueDate; }

    public LocalDateTime getPaymentDue() { return paymentDue; }

    public BigDecimal getAmount() { return amount; }

    public String getCompanyName() { return companyName; }

    public String getTaxId() { return taxId; }

    public String getAddress() { return address; }



    public void setEventId(Long eventId) { this.eventId = eventId; }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setPreInvoiceId(Long preInvoiceId) { this.preInvoiceId = preInvoiceId; }

    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public void setIssueDate(LocalDateTime issueDate) { this.issueDate = issueDate; }

    public void setPaymentDue(LocalDateTime paymentDue) { this.paymentDue = paymentDue; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public void setTaxId(String taxId) { this.taxId = taxId; }

    public void setAddress(String address) { this.address = address; }
}
