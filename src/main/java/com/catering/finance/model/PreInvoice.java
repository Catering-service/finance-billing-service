package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "pre_invoices")


public class PreInvoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer eventId;
    private String preInvoiceNumber;
    private LocalDateTime issueDate;
    private LocalDateTime validUntil;
    private BigDecimal totalPrice;
    private String status;


    // No-arg constructor

    public PreInvoice(){

    }

    // All-arg constructor

    public PreInvoice(Integer eventId, String preInvoiceNumber,
                      LocalDateTime issueDate, LocalDateTime validUntil, BigDecimal totalPrice,
                      String status){
        this.eventId = eventId;
        this.preInvoiceNumber = preInvoiceNumber;
        this.issueDate = issueDate;
        this.validUntil = validUntil;
        this.totalPrice = totalPrice;
        this.status = status;
    }


    // Get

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


    // Set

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

    // Equals
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof PreInvoice that)) return false;
        return id!=null && id.equals(that.id) && eventId.equals(that.eventId) && preInvoiceNumber.equals(that.preInvoiceNumber) &&
                issueDate.equals(that.issueDate) && validUntil.equals(that.validUntil) && totalPrice.equals(that.totalPrice) &&
                status.equals(that.status);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
