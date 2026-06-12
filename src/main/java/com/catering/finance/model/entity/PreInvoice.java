package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.math.BigDecimal;
@Entity
@Table(name = "pre_invoices")


public class PreInvoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Event ID is required")
    private Integer eventId;

    @Email
    @Size(max = 100)
    @NotNull(message = "User e-mail cannot be null")
    private String userEmail;

    private String eventName;

    private String clientName;

    private String clientAddress;

    private LocalDateTime eventDate;

    @NotBlank(message = "Pre-invoice number cannot be blank")
    @Size(max = 50, message = "Pre-invoice number must be less than 50 characters")
    @Column(name = "pre_invoice_number", nullable = false, unique = true)
    private String preInvoiceNumber;

    @NotNull(message = "Issue date is required")
    @FutureOrPresent(message = "Issue date must be in the present or future")
    private LocalDateTime issueDate;

    @NotNull(message = "Valid until date is required")
    @Future(message = "Valid until must be in the future")
    private LocalDateTime validUntil;

    @AssertTrue(message = "Valid until must be after issue date")
    public boolean isValidPeriod() {
        if (issueDate == null || validUntil == null) return true;
        return validUntil.isAfter(issueDate);
    }

    @NotNull(message = "Total price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total price must be greater than 0")
    private BigDecimal totalPrice;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "PENDING|PAID|CANCELLED", message = "Invalid status")
    private String status;

    // No-arg constructor

    public PreInvoice(){

    }

    // All-arg constructor

    public PreInvoice(Integer eventId, String preInvoiceNumber, String userEmail, String eventName,
                      String clientName, String clientAddress, LocalDateTime eventDate,
                      LocalDateTime issueDate, LocalDateTime validUntil, BigDecimal totalPrice, String status){
        this.eventId = eventId;
        this.preInvoiceNumber = preInvoiceNumber;
        this.userEmail = userEmail;
        this.eventName = eventName;
        this.clientName = clientName;
        this.clientAddress = clientAddress;
        this.eventDate = eventDate;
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

    public String getUserEmail() {
        return userEmail;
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

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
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
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
