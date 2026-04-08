package com.catering.finance.model;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "payment_type")
@Data
public class PaymentType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String paymentType;
}
