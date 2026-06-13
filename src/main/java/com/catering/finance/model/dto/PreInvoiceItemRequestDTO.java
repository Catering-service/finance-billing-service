package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class PreInvoiceItemRequestDTO {

    @NotNull(message = "Pre-invoice-id is required")
    private Integer preInvoiceId;

    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;

    @NotNull(message = "Item type id is required")
    private Integer itemTypeId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    private BigDecimal unitPrice;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be greater than 0")
    private BigDecimal totalAmount;

    private BigDecimal originalUnitPrice;
    private BigDecimal discountPercent;

    public PreInvoiceItemRequestDTO(){}

    public PreInvoiceItemRequestDTO(Integer pre_invoice_id, String description, Integer item_type_id,
                                    Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.preInvoiceId = pre_invoice_id;
        this.description = description;
        this.itemTypeId = item_type_id;
        this.quantity = quantity;
        this.unitPrice = unit_price;
        this.totalAmount = total_amount;
    }

    // Get

    public Integer getPreInvoiceId() {
        return preInvoiceId;
    }

    public String getDescription(){
        return description;
    }

    public Integer getItemTypeId(){
        return itemTypeId;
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

    public void setPreInvoiceId(Integer pre_invoice_id) {
        this.preInvoiceId = pre_invoice_id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItemTypeId(Integer item_type_id) {
        this.itemTypeId = item_type_id;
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
}
