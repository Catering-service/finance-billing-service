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

    // Extended fields for enriched invoice email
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
