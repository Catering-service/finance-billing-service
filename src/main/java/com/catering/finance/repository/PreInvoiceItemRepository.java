package com.catering.finance.repository;

import com.catering.finance.model.entity.PreInvoiceItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PreInvoiceItemRepository  extends JpaRepository<PreInvoiceItem, Integer>{
    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "itemType"
    })
    Page<PreInvoiceItem> findAll(Pageable pageable);
    @Override
    @EntityGraph(attributePaths = {
            "preInvoice",
            "itemType"
    })
    Optional<PreInvoiceItem> findById(Integer id);

    List<PreInvoiceItem> findByPreInvoiceId(Integer preInvoiceId);

}
