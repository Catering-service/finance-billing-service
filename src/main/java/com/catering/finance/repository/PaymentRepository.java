package com.catering.finance.repository;

import com.catering.finance.model.Payment;
import com.catering.finance.model.PaymentType;
import com.catering.finance.model.PreInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment, Integer>{
}
