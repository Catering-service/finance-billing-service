package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.PreInvoice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PreInvoiceRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        preInvoiceRepository.save(new PreInvoice(
                1,
                "PRE-5001",
                "useremail@gmail.com",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        ));

        preInvoiceRepository.save(new PreInvoice(
                2,
                "PRE-5002",
                "useremail@gmail.com",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        ));

        getHibernateStatistics().clear();

        // WHEN
        preInvoiceRepository.findAll();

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
        PreInvoice preInvoice = preInvoiceRepository.save(
                new PreInvoice(
                        1,
                        "PRE-5001",
                        "useremail@gmail.com",
                        "Event 1",
                        "Client 1",
                        "Client Address 1",
                        LocalDateTime.now().plusHours(12),
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10),
                        new BigDecimal("100000"),
                        "PENDING"
                )
        );

        getHibernateStatistics().clear();

        // WHEN
        preInvoiceRepository.findById(preInvoice.getId());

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