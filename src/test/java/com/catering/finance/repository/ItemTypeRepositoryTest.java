package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.ItemType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemTypeRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    private String suffix;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
        suffix = String.valueOf(System.nanoTime());
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {
        itemTypeRepository.save(
                new ItemType("New item type 1 " + suffix, new BigDecimal("2500"), "Catering")
        );

        itemTypeRepository.save(
                new ItemType("New item type 2 " + suffix, new BigDecimal("2500"), "Catering")
        );

        getHibernateStatistics().clear();

        itemTypeRepository.findAll();

        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {
        ItemType itemType = itemTypeRepository.save(
                new ItemType("New item type 3 " + suffix, new BigDecimal("2500"), "Catering")
        );

        getHibernateStatistics().clear();

        itemTypeRepository.findById(itemType.getId());

        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }
}