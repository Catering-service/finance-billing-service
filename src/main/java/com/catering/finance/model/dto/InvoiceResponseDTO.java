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

    // Extended fields for email
    private String eventDate;
    private String eventLocation;
    private Integer guestCount;
    private Double pricePerGuest;
    private Double menuTotal;
    private Double subtotalBeforeDiscount;
    private Integer loyaltyDiscountPercent;
    private Double loyaltyDiscountAmount;
    private String menuItems;
    private Integer loyaltyPoints;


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

    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }

    public String getEventLocation() { return eventLocation; }
    public void setEventLocation(String eventLocation) { this.eventLocation = eventLocation; }

    public Integer getGuestCount() { return guestCount; }
    public void setGuestCount(Integer guestCount) { this.guestCount = guestCount; }

    public String getMenuItems() { return menuItems; }
    public void setMenuItems(String menuItems) { this.menuItems = menuItems; }

    public Double getPricePerGuest() { return pricePerGuest; }
    public void setPricePerGuest(Double pricePerGuest) { this.pricePerGuest = pricePerGuest; }

    public Double getMenuTotal() { return menuTotal; }
    public void setMenuTotal(Double menuTotal) { this.menuTotal = menuTotal; }

    public Double getSubtotalBeforeDiscount() { return subtotalBeforeDiscount; }
    public void setSubtotalBeforeDiscount(Double subtotalBeforeDiscount) { this.subtotalBeforeDiscount = subtotalBeforeDiscount; }

    public Integer getLoyaltyDiscountPercent() { return loyaltyDiscountPercent; }
    public void setLoyaltyDiscountPercent(Integer loyaltyDiscountPercent) { this.loyaltyDiscountPercent = loyaltyDiscountPercent; }

    public Double getLoyaltyDiscountAmount() { return loyaltyDiscountAmount; }
    public void setLoyaltyDiscountAmount(Double loyaltyDiscountAmount) { this.loyaltyDiscountAmount = loyaltyDiscountAmount; }

    public Integer getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(Integer loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
}
