package com.catering.finance.repository;

import com.catering.finance.model.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment, Integer>{
}
