package com.catering.finance.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class PreInvoiceItemRequestDTO {

    @NotNull(message = "Pre-invoice-id is required")
    private Integer pre_invoice_id;

    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;

    @NotNull(message = "Item type id is required")
    private Integer item_type_id;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    private BigDecimal unit_price;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be greater than 0")
    private BigDecimal total_amount;

    public PreInvoiceItemRequestDTO(){}

    public PreInvoiceItemRequestDTO(Integer pre_invoice_id, String description, Integer item_type_id,
                                    Integer quantity, BigDecimal unit_price, BigDecimal total_amount){
        this.pre_invoice_id = pre_invoice_id;
        this.description = description;
        this.item_type_id = item_type_id;
        this.quantity = quantity;
        this.unit_price = unit_price;
        this.total_amount = total_amount;
    }

    // Get

    public Integer getPre_invoice_id() {
        return pre_invoice_id;
    }

    public String getDescription(){
        return description;
    }

    public Integer getItem_type_id(){
        return item_type_id;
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

    public void setPre_invoice_id(Integer pre_invoice_id) {
        this.pre_invoice_id = pre_invoice_id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItem_type_id(Integer item_type_id) {
        this.item_type_id = item_type_id;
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
