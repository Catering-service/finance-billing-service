package com.catering.finance.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public class PreInvoiceResponseDTO {

    private Integer id;
    private Integer eventId;
    private String preInvoiceNumber;
    private LocalDateTime issueDate;
    private LocalDateTime validUntil;
    private BigDecimal totalPrice;
    private String status;


    public PreInvoiceResponseDTO(){}

    public PreInvoiceResponseDTO(Integer id, Integer eventId, String preInvoiceNumber, LocalDateTime issueDate,
                                 LocalDateTime validUntil, BigDecimal totalPrice, String status){
        this.id = id;
        this.eventId = eventId;
        this.preInvoiceNumber = preInvoiceNumber;
        this.issueDate = issueDate;
        this.validUntil = validUntil;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // get & set

    public Integer getId() {
        return id;
    }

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


    public void setId(Integer id) {
        this.id = id;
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
