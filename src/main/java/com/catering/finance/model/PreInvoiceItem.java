package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
@Entity
@Table(name = "pre_invoice_items")

public class PreInvoiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "pre_invoice_id")
    private PreInvoice pre_invoice;
    private String description;

    @ManyToOne
    @JoinColumn(name = "item_type_id")
    private ItemType item_type;
    private Integer quantity;
    private BigDecimal unit_price;
    private BigDecimal total_amount;

    // No-arg constructor

    public PreInvoiceItem(){

    }

    // All-arg constructor

    public PreInvoiceItem(PreInvoice pre_invoice_id, String description, ItemType item_type_id,
                          Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.pre_invoice = pre_invoice_id;
        this.description = description;
        this.item_type = item_type_id;
        this.quantity = quantity;
        this.unit_price = unit_price;
        this.total_amount = total_amount;
    }


    // Get

    public Integer getId() {
        return id;
    }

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


    public void setId(Integer id) {
        this.id = id;
    }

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

    // Equals
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof PreInvoiceItem that)) return false;
        return id!= null && id.equals(that.id) && pre_invoice.equals(that.pre_invoice) &&
                description.equals(that.description) && item_type.equals(that.item_type) &&
                quantity.equals(that.quantity) && unit_price.equals(that.unit_price) &&
                total_amount.equals(that.total_amount);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
