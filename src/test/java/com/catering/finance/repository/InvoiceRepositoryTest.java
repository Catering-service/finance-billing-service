package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.Invoice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InvoiceRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        invoiceRepository.save(new Invoice(
                "INV-001",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10)
        ));

        invoiceRepository.save(new Invoice(
                "INV-002",
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(12)
        ));

        getHibernateStatistics().clear();

        // WHEN
        invoiceRepository.findAll();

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
        Invoice invoice = invoiceRepository.save(
                new Invoice(
                        "INV-003",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(15)
                )
        );

        getHibernateStatistics().clear();

        // WHEN
        invoiceRepository.findById(invoice.getId());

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