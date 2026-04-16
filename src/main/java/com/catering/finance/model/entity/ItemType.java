package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "item_type")

public class ItemType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name cannot be blank")
    @Size(max = 50, message = "Name must be less than 50 characters")
    @Column(unique = true)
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
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}
