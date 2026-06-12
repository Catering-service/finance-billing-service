package com.catering.finance.repository;

import com.catering.finance.model.entity.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
    @Override
    Page<Invoice> findAll(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {"preInvoice"})
    Optional<Invoice> findById(Integer id);

    Page<Invoice> findByUserEmail(String userEmail, Pageable pageable);
}
