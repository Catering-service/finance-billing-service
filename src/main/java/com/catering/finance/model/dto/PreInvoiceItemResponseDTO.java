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
    public PreInvoice getPre_invoice() {
        return preInvoice;
    }

    public String getDescription(){
        return description;
    }

    public ItemType getItem_type(){
        return itemType;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnit_price() {
        return unitPrice;
    }

    public BigDecimal getTotal_amount() {
        return totalAmount;
    }

    // Set


    public void setId(Integer id) { this.id = id; }
    public void setPre_invoice(PreInvoice pre_invoice) {
        this.preInvoice = pre_invoice;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItem_type(ItemType item_type) {
        this.itemType = item_type;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnit_price(BigDecimal unit_price) {
        this.unitPrice = unit_price;
    }

    public void setTotal_amount(BigDecimal total_amount) {
        this.totalAmount = total_amount;
    }
}
