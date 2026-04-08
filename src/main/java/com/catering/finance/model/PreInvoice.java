package com.catering.finance.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "pre_invoices")
@Data
public class PreInvoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer eventId;
    private String preInvoiceNumber;
    private LocalDateTime issueDate;
    private LocalDateTime validUntil;
    private BigDecimal totalPrice;
    private String status;

}
