package com.catering.finance.repository;

import com.catering.finance.model.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{

    @Query(
            value = "SELECT p FROM Payment p " +
                    "JOIN FETCH p.preInvoice " +
                    "JOIN FETCH p.paymentType " +
                    "LEFT JOIN FETCH p.invoice",
            countQuery = "SELECT count(p) FROM Payment p"
    )
    Page<Payment> findAllOptimized(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "paymentType",
            "invoice"
    })
    Page<Payment> findAll(Pageable pageable);

    @Query("SELECT p FROM Payment p " +
            "JOIN FETCH p.preInvoice " +
            "JOIN FETCH p.paymentType " +
            "LEFT JOIN FETCH p.invoice " +
            "WHERE p.id = :id")
    Optional<Payment> findByIdOptimized(@Param("id") Integer id);

    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "paymentType",
            "invoice"
    })
    Optional<Payment> findById(Integer id);
}
