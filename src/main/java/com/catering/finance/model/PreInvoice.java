package com.catering.finance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "pre_invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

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
