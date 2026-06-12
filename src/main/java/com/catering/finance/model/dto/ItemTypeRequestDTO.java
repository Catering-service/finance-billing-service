package com.catering.finance.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ItemTypeRequestDTO {

    @NotBlank(message = "Name cannot be blank")
    @Size(max = 50, message = "Name must be less than 50 characters")
    private String name;

    private BigDecimal price;

    private String category;

    public ItemTypeRequestDTO(){}

    public ItemTypeRequestDTO(String name, BigDecimal price, String category){
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Get

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    // Set

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
