package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity
@Table(name = "item_type")

public class ItemType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;


    // No-arg constructor

    public ItemType(){

    }

    // All-arg constructor

    public ItemType(String name){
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


    // Equals
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof ItemType that)) return false;
        return id!= null && id.equals(that.id) && name.equals(that.name);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
