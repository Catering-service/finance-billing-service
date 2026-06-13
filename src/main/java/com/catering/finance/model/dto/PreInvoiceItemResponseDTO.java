package com.catering.finance.model.dto;

import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class PreInvoiceItemResponseDTO {

    private Integer id;

    private PreInvoice preInvoice;

    private String description;

    private ItemType itemType;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalAmount;

    private BigDecimal originalUnitPrice;
    private BigDecimal discountPercent;

    public PreInvoiceItemResponseDTO(){}

    public PreInvoiceItemResponseDTO(Integer id, PreInvoice preInvoice, String description, ItemType item_type,
                                     Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.id = id;
        this.preInvoice = preInvoice;
        this.description = description;
        this.itemType = item_type;
        this.quantity = quantity;
        this.unitPrice = unit_price;
        this.totalAmount = total_amount;
    }


    // Get

    public Integer getId() { return id; }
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


    public void setId(Integer id) { this.id = id; }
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
}
