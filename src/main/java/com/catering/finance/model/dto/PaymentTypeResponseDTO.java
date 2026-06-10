package com.catering.finance.model.dto;

public class PaymentTypeResponseDTO {

    private Integer id;

    private String name;

    public PaymentTypeResponseDTO(){}

    public PaymentTypeResponseDTO(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    // Get

    public Integer getId() {
        return id;
    }

    public String getName(){
        return name;
    }


    // Set

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
