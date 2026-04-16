package com.catering.finance.repository;

import com.catering.finance.model.entity.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemTypeRepository extends JpaRepository<ItemType, Integer>{
}

