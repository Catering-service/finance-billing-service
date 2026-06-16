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

    private String suffix;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
        suffix = String.valueOf(System.nanoTime());
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {
        preInvoiceRepository.save(new PreInvoice(
                1,
                "PRE-5001-" + suffix,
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
                "PRE-5002-" + suffix,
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

        preInvoiceRepository.findAll();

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
        PreInvoice preInvoice = preInvoiceRepository.save(new PreInvoice(
                3,
                "PRE-5003-" + suffix,
                "useremail3@gmail.com",
                "Event 3",
                "Client 3",
                "Client Address 3",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("100000"),
                "PENDING"
        ));

        getHibernateStatistics().clear();

        preInvoiceRepository.findById(preInvoice.getId());

        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }
}