package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class PreInvoiceRequestDTO {
    @NotNull
    private Integer eventId;

    @NotBlank
    @Size(max = 50)
    private String preInvoiceNumber;

    @NotNull
    private LocalDateTime issueDate;

    @NotNull
    private LocalDateTime validUntil;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal totalPrice;

    @NotBlank
    @Pattern(regexp = "PENDING|PAID|CANCELLED")
    private String status;


    public PreInvoiceRequestDTO(){}

    public PreInvoiceRequestDTO(Integer eventId, String preInvoiceNumber, LocalDateTime issueDate,
                                LocalDateTime validUntil, BigDecimal totalPrice, String status){
        this.eventId = eventId;
        this.preInvoiceNumber = preInvoiceNumber;
        this.issueDate = issueDate;
        this.validUntil = validUntil;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    //get & set

    public Integer getEventId() {
        return eventId;
    }

    public String getPreInvoiceNumber(){
        return preInvoiceNumber;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public LocalDateTime getValidUntil() {
        return validUntil;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }


    public void setEventId(Integer eventId) {
        this.eventId = eventId;
    }

    public void setPreInvoiceNumber(String preInvoiceNumber) {
        this.preInvoiceNumber = preInvoiceNumber;
    }

    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }

    public void setValidUntil(LocalDateTime validUntil) {
        this.validUntil = validUntil;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
