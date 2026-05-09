package com.catering.finance.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ItemTypeRequestDTO {

    @NotBlank(message = "Name cannot be blank")
    @Size(max = 50, message = "Name must be less than 50 characters")
    private String name;

    public ItemTypeRequestDTO(){}

    public ItemTypeRequestDTO(String name){
        this.name = name;
    }

    // Get

    public String getName() {
        return name;
    }


    // Set

    public void setName(String name) {
        this.name = name;
    }

}
