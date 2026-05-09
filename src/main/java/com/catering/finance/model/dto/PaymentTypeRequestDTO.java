package com.catering.finance.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PaymentTypeRequestDTO {

    @NotBlank(message = "Payment type cannot be blank")
    @Size(max = 50, message = "Payment type be less than 50 characters")
    private String paymentType;

    public PaymentTypeRequestDTO(){}

    public PaymentTypeRequestDTO(String paymentType){
        this.paymentType = paymentType;
    }

    // Get

    public String  getPaymentType(){
        return paymentType;
    }


    // Set

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
}
