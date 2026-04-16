package com.catering.finance.repository;

import com.catering.finance.model.entity.PreInvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PreInvoiceItemRepository  extends JpaRepository<PreInvoiceItem, Integer>{
}
