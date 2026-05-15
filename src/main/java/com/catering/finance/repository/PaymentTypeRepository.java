package com.catering.finance.repository;

import com.catering.finance.model.entity.PaymentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentTypeRepository extends JpaRepository<PaymentType, Integer>{
    Page<PaymentType> findAll(Pageable pageable);
}
