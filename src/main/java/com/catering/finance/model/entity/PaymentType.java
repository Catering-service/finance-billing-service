package com.catering.finance.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "payment_type")

public class PaymentType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Payment type cannot be blank")
    @Size(max = 50, message = "Payment type be less than 50 characters")
    @Column(unique = true)
    private String name;


    // No-arg constructor

    public PaymentType(){

    }

    // All-arg constructor

    public PaymentType(String paymentType){
        this.name = paymentType;
    }


    // Get

    public Integer getId() {
        return id;
    }

    public String  getName(){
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
        if (this == o) return true;
        if(!(o instanceof PaymentType that)) return false;
        return id != null && id.equals(that.id);
    }

    // Hash
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
