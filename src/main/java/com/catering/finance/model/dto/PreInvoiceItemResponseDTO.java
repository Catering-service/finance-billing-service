package com.catering.finance.model.dto;

import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class PreInvoiceItemResponseDTO {

    private Integer id;

    private PreInvoice pre_invoice;

    private String description;

    private ItemType item_type;

    private Integer quantity;

    private BigDecimal unit_price;

    private BigDecimal total_amount;

    public PreInvoiceItemResponseDTO(){}

    public PreInvoiceItemResponseDTO(Integer id, PreInvoice preInvoice, String description, ItemType item_type,
                                     Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.id = id;
        this.pre_invoice = preInvoice;
        this.description = description;
        this.item_type = item_type;
        this.quantity = quantity;
        this.unit_price = unit_price;
        this.total_amount = total_amount;
    }


    // Get

    public Integer getId() { return id; }
    public PreInvoice getPre_invoice() {
        return pre_invoice;
    }

    public String getDescription(){
        return description;
    }

    public ItemType getItem_type(){
        return item_type;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnit_price() {
        return unit_price;
    }

    public BigDecimal getTotal_amount() {
        return total_amount;
    }

    // Set


    public void setId(Integer id) { this.id = id; }
    public void setPre_invoice(PreInvoice pre_invoice) {
        this.pre_invoice = pre_invoice;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItem_type(ItemType item_type) {
        this.item_type = item_type;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnit_price(BigDecimal unit_price) {
        this.unit_price = unit_price;
    }

    public void setTotal_amount(BigDecimal total_amount) {
        this.total_amount = total_amount;
    }
}
