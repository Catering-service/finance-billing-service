package com.catering.finance.model.dto;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentRequestDTO {

    private Integer preInvoiceId;

    @NotNull
    private Integer paymentTypeId;

    @Email
    private String userEmail;

    @NotNull
    private Long eventId;

    @NotNull
    private LocalDateTime date;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal price;

    private Integer invoiceId;

    public PaymentRequestDTO(){}

    public PaymentRequestDTO(Integer preInvoiceId, Integer paymentTypeId, String userEmail,
                              Long eventId, LocalDateTime date, BigDecimal price, Integer invoiceId){
        this.preInvoiceId = preInvoiceId;
        this.paymentTypeId = paymentTypeId;
        this.userEmail = userEmail;
        this.eventId = eventId;
        this.date = date;
        this.price = price;
        this.invoiceId = invoiceId;
    }
    // get & set

    public Integer getPreInvoiceId(){ return preInvoiceId; }

    public Integer getPaymentTypeId() { return paymentTypeId; }

    public String getUserEmail() { return userEmail; }

    public Long getEventId() { return eventId; }

    public LocalDateTime getDate() { return date; }

    public BigDecimal getPrice() { return price; }

    public Integer getInvoiceId() { return invoiceId; }

    public void setPreInvoiceId(Integer preInvoiceId) { this.preInvoiceId = preInvoiceId; }
    public void setPaymentTypeId(Integer paymentTypeId) { this.paymentTypeId = paymentTypeId; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public void setEventId(Long eventId) { this.eventId = eventId; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setInvoiceId(Integer invoiceId) { this.invoiceId = invoiceId; }
}

