package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PaymentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


class PaymentTypeRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PaymentTypeRepository paymentTypeRepository;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        paymentTypeRepository.save(new PaymentType("New payment type"));

        paymentTypeRepository.save(new PaymentType("New payment type 2"));

        getHibernateStatistics().clear();

        // WHEN
        paymentTypeRepository.findAll();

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
        PaymentType paymentType = paymentTypeRepository.save(new PaymentType("New payment type"));

        getHibernateStatistics().clear();

        // WHEN
        paymentTypeRepository.findById(paymentType.getId());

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