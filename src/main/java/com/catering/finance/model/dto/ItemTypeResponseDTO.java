package com.catering.finance.model.dto;

import java.math.BigDecimal;

public class ItemTypeResponseDTO {

    private Integer id;
    private String name;

    private BigDecimal price;

    private String category;

    public ItemTypeResponseDTO(){}

    public ItemTypeResponseDTO(Integer id, String name, BigDecimal price, String category){
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Get


    public Integer getId() {
        return id;
    }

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

    public void setId(Integer id) {
        this.id = id;
    }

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
