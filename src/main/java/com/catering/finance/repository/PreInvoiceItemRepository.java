package com.catering.finance.repository;

import com.catering.finance.model.entity.PreInvoiceItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface PreInvoiceItemRepository  extends JpaRepository<PreInvoiceItem, Integer>{

    @Query(
            value = "SELECT pii FROM PreInvoiceItem pii " +
                    "JOIN FETCH pii.pre_invoice " +
                    "JOIN FETCH pii.item_type",
            countQuery = "SELECT count(pii) FROM PreInvoiceItem pii"
    )
    Page<PreInvoiceItem> findAllOptimized(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {
            "pre_invoice",
            "item_type"
    })
    Page<PreInvoiceItem> findAll(Pageable pageable);

    @Query("SELECT pii FROM PreInvoiceItem pii " +
            "JOIN FETCH pii.pre_invoice " +
            "JOIN FETCH pii.item_type " +
            "WHERE pii.id = :id")
    Optional<PreInvoiceItem> findByIdOptimized(
            @Param("id") Integer id
    );

    @Override
    @EntityGraph(attributePaths = {
            "pre_invoice",
            "item_type"
    })
    Optional<PreInvoiceItem> findById(Integer id);

}
