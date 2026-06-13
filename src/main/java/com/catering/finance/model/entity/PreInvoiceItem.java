package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
@Entity
@Table(name = "pre_invoice_items")

public class PreInvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Pre-invoice is required")
    @ManyToOne
    @JoinColumn(name = "pre_invoice_id", nullable = false)
    private PreInvoice preInvoice;

    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;

    @NotNull(message = "Item type is required")
    @ManyToOne
    @JoinColumn(name = "item_type_id", nullable = false)
    private ItemType itemType;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    private BigDecimal unitPrice;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be greater than 0")
    private BigDecimal totalAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal originalUnitPrice;
    @Column(precision = 10, scale = 2)
    private BigDecimal discountPercent;

    @AssertTrue(message = "Total amount must equal quantity * unit price")
    public boolean isTotalValid() {
        if (quantity == null || unitPrice == null || totalAmount == null) return true;

        BigDecimal expected = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return expected.compareTo(totalAmount) == 0;
    }
    // No-arg constructor

    public PreInvoiceItem(){

    }

    // All-arg constructor

    public PreInvoiceItem(PreInvoice pre_invoice_id, String description, ItemType item_type_id,
                          Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.preInvoice = pre_invoice_id;
        this.description = description;
        this.itemType = item_type_id;
        this.quantity = quantity;
        this.unitPrice = unit_price;
        this.totalAmount = total_amount;
    }


    // Get

    public Integer getId() {
        return id;
    }

    public PreInvoice getPreInvoice() {
        return preInvoice;
    }

    public String getDescription(){
        return description;
    }

    public ItemType getItemType(){
        return itemType;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    public BigDecimal getOriginalUnitPrice() { return originalUnitPrice; }
    public BigDecimal getDiscountPercent() { return discountPercent; }

    // Set


    public void setId(Integer id) {
        this.id = id;
    }

    public void setPreInvoice(PreInvoice pre_invoice) {
        this.preInvoice = pre_invoice;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItemType(ItemType item_type) {
        this.itemType = item_type;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unit_price) {
        this.unitPrice = unit_price;
    }

    public void setTotalAmount(BigDecimal total_amount) {
        this.totalAmount = total_amount;
    }

    public void setOriginalUnitPrice(BigDecimal v) { this.originalUnitPrice = v; }
    public void setDiscountPercent(BigDecimal v) { this.discountPercent = v; }

    // Equals
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof PreInvoiceItem that)) return false;
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
