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
    private PreInvoice pre_invoice;

    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;

    @NotNull(message = "Item type is required")
    @ManyToOne
    @JoinColumn(name = "item_type_id", nullable = false)
    private ItemType item_type;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    private BigDecimal unit_price;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be greater than 0")
    private BigDecimal total_amount;

    @AssertTrue(message = "Total amount must equal quantity * unit price")
    public boolean isTotalValid() {
        if (quantity == null || unit_price == null || total_amount == null) return true;

        BigDecimal expected = unit_price.multiply(BigDecimal.valueOf(quantity));
        return expected.compareTo(total_amount) == 0;
    }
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
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
