package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


class PreInvoiceItemRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PreInvoiceItemRepository preInvoiceItemRepository;

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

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

        PreInvoice preInvoice =
                preInvoiceRepository.save(new PreInvoice(1, "INV-001", LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10), new BigDecimal("1000.00"), "PENDING"));

        ItemType itemType =
                itemTypeRepository.save(new ItemType("Item type"));


        preInvoiceItemRepository.save(new PreInvoiceItem(
                preInvoice,
                "Description",
                itemType,
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        ));



        getHibernateStatistics().clear();

        // WHEN
        preInvoiceItemRepository.findAll();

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

        PreInvoice preInvoice =
                preInvoiceRepository.save(new PreInvoice(1, "INV-001", LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10), new BigDecimal("1000.00"), "PENDING"));

        ItemType itemType =
                itemTypeRepository.save(new ItemType("Item type"));


        preInvoiceItemRepository.save(new PreInvoiceItem(
                preInvoice,
                "Description",
                itemType,
                12,
                new BigDecimal("1000"),
                new BigDecimal("12000")
        ));


        getHibernateStatistics().clear();

        // WHEN
        preInvoiceItemRepository.findById(itemType.getId());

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
