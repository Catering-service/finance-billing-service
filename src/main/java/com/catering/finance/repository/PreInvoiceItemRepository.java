package com.catering.finance.repository;

import com.catering.finance.model.entity.PreInvoiceItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PreInvoiceItemRepository  extends JpaRepository<PreInvoiceItem, Integer>{
    @Override
    @EntityGraph(attributePaths = {
            "pre_invoice",
            "item_type"
    })
    Page<PreInvoiceItem> findAll(Pageable pageable);
    @Override
    @EntityGraph(attributePaths = {
            "pre_invoice",
            "item_type"
    })
    Optional<PreInvoiceItem> findById(Integer id);

}
