package com.catering.finance.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PaymentTypeRequestDTO {

    @NotBlank(message = "Payment type cannot be blank")
    @Size(max = 50, message = "Payment type be less than 50 characters")
    private String name;

    public PaymentTypeRequestDTO(){}

    public PaymentTypeRequestDTO(String name){
        this.name = name;
    }

    // Get

    public String  getName(){
        return name;
    }


    // Set

    public void setName(String name) {
        this.name = name;
    }
}
