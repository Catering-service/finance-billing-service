package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class PreInvoiceRequestDTO {
    @NotNull
    private Integer eventId;

    private String eventName;

    private String clientName;

    private String clientAddress;

    private LocalDateTime eventDate;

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

    private String extraData;


    public PreInvoiceRequestDTO(){}

    public PreInvoiceRequestDTO(Integer eventId, String preInvoiceNumber, String eventName, String clientName, String clientAddress,
                                LocalDateTime issueDate, LocalDateTime eventDate, LocalDateTime validUntil, BigDecimal totalPrice, String status){
        this.eventId = eventId;
        this.preInvoiceNumber = preInvoiceNumber;
        this.eventName = eventName;
        this.clientName = clientName;
        this.clientAddress = clientAddress;
        this.eventDate = eventDate;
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

    public String getEventName() {
        return eventName;
    }

    public String getClientName() {
        return clientName;
    }

    public String getClientAddress() {
        return clientAddress;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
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
    public String getExtraData() { return extraData; }


    public void setEventId(Integer eventId) {
        this.eventId = eventId;
    }

    public void setPreInvoiceNumber(String preInvoiceNumber) {
        this.preInvoiceNumber = preInvoiceNumber;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setClientAddress(String clientAddress) {
        this.clientAddress = clientAddress;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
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

    public void setExtraData(String v) { this.extraData = v; }
}
