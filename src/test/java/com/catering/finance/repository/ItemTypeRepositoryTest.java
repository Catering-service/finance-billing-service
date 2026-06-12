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

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        itemTypeRepository.save(new ItemType("New item type", new BigDecimal(2500), "Catering"));

        itemTypeRepository.save(new ItemType("New item type 2", new BigDecimal(2500), "Catering"));

        getHibernateStatistics().clear();

        // WHEN
        itemTypeRepository.findAll();

        // THEN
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

        // GIVEN
        ItemType itemType = itemTypeRepository.save(new ItemType("New item type", new BigDecimal(2500), "Catering"));

        getHibernateStatistics().clear();

        // WHEN
        itemTypeRepository.findById(itemType.getId());

        // THEN
        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }
}
