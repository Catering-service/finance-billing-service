package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


class PaymentRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

    @Autowired
    private PaymentTypeRepository paymentTypeRepository;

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

        PreInvoice preInvoice =
                preInvoiceRepository.save(new PreInvoice(1, "INV-001",LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10), new BigDecimal("1000.00"), "PENDING"));

        PaymentType paymentType =
                paymentTypeRepository.save(new PaymentType("payment type"));

        Invoice invoice =
                invoiceRepository.save(new Invoice("INV-001",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10)));

        paymentRepository.save(new Payment(
                preInvoice,
                paymentType,
                "Executor 1",
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                true,
                invoice
        ));



        getHibernateStatistics().clear();

        // WHEN
        paymentRepository.findAll();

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
                preInvoiceRepository.save(new PreInvoice(1, "INV-001",LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10), new BigDecimal("1000.00"), "PENDING"));

        PaymentType paymentType =
                paymentTypeRepository.save(new PaymentType("payment type"));

        Invoice invoice =
                invoiceRepository.save(new Invoice("INV-001",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10)));


        Payment payment = paymentRepository.save(
                new Payment(
                        preInvoice,
                        paymentType,
                        "Executor 1",
                        LocalDateTime.now().minusDays(10),
                        new BigDecimal("100000.00"),
                        true,
                        invoice
        ));

        getHibernateStatistics().clear();

        // WHEN
        paymentRepository.findById(payment.getId());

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
