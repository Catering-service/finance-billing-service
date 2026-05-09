package com.catering.finance.model.dto;

public class ItemTypeResponseDTO {

    private Integer id;
    private String name;

    public ItemTypeResponseDTO(){}

    public ItemTypeResponseDTO(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    // Get


    public Integer getId() {
        return id;
    }

    public String getName() {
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
