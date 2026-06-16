package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.PaymentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentTypeRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PaymentTypeRepository paymentTypeRepository;

    private String suffix;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);
        suffix = String.valueOf(System.nanoTime());
    }

    @Test
    void findAll_ShouldExecuteExactlyOneQuery() {
        paymentTypeRepository.save(new PaymentType("New payment type 1 " + suffix));
        paymentTypeRepository.save(new PaymentType("New payment type 2 " + suffix));

        getHibernateStatistics().clear();

        paymentTypeRepository.findAll();

        long queryCount = getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {
        PaymentType paymentType =
                paymentTypeRepository.save(new PaymentType("New payment type 3 " + suffix));

        getHibernateStatistics().clear();

        paymentTypeRepository.findById(paymentType.getId());

        long queryCount = getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 problem detected! Expected 1 query but found: " + queryCount
        );
    }
}