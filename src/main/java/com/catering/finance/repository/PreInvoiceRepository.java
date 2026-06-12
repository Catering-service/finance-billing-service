package com.catering.finance.repository;

import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PreInvoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PreInvoiceRepository extends JpaRepository<PreInvoice, Integer>{
    Page<PreInvoice> findAll(Pageable pageable);

    Page<PreInvoice> findByUserEmail(String userEmail, Pageable pageable);
}
