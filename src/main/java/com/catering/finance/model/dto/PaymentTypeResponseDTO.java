package com.catering.finance.model.dto;

public class PaymentTypeResponseDTO {

    private Integer id;

    private String paymentType;

    public PaymentTypeResponseDTO(){}

    public PaymentTypeResponseDTO(Integer id, String paymentType){
        this.id = id;
        this.paymentType = paymentType;
    }

    // Get

    public Integer getId() {
        return id;
    }

    public String  getPaymentType(){
        return paymentType;
    }


    // Set

    public void setId(Integer id) {
        this.id = id;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
}
