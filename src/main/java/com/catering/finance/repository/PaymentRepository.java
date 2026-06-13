package com.catering.finance.repository;

import com.catering.finance.model.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{
    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "paymentType",
            "invoice"
    })
    Page<Payment> findAll(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "paymentType",
            "invoice"
    })
    Optional<Payment> findById(Integer id);

    @EntityGraph(attributePaths = {
            "preInvoice",
            "paymentType",
            "invoice"
    })
    List<Payment> findByEventId(Long eventId);
}
