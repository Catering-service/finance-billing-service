package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static java.lang.Long.valueOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@Transactional
class PaymentRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

    @Autowired
    private PaymentTypeRepository paymentTypeRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private EntityManager entityManager;

    private PreInvoice preInvoice;
    private PaymentType paymentType;
    private Invoice invoice;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);

        preInvoice = preInvoiceRepository.save(
                new PreInvoice(
                        1,
                        "INV-001",
                        "useremail1@gmail.com",
                        "Event 1",
                        "Client 1",
                        "Client Address 1",
                        LocalDateTime.now().plusHours(12),
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10),
                        new BigDecimal("1000.00"),
                        "PENDING"
                )
        );

        paymentType = paymentTypeRepository.save(
                new PaymentType("payment type")
        );

        invoice = invoiceRepository.save(
                new Invoice(
                        "INV-001",
                        5L,
                        "email2@gmail.com",
                        "Korporativna večera TechCorp",
                        preInvoice,
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(10),
                        new BigDecimal("1000.00"),
                        "PENDING",
                        LocalDateTime.now().plusDays(15)
                )
        );
    }

    @Test
    void findAll_ShouldExecuteExactlyTwoQueries() {

        // GIVEN
        paymentRepository.save(new Payment(
                preInvoice,
                paymentType,
                "email1@gmial.com",
                5L,
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                invoice
        ));

        paymentRepository.save(new Payment(
                preInvoice,
                paymentType,
                "email2@email.com",
                3L,
                LocalDateTime.now().minusDays(5),
                new BigDecimal("200000.00"),
                invoice
        ));

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        // WHEN
        Page<Payment> paymentPage =
                paymentRepository.findAll(PageRequest.of(0, 10));

        for (Payment payment : paymentPage.getContent()) {

            assertNotNull(payment.getPreInvoice().getPreInvoiceNumber());
            assertNotNull(payment.getPaymentType().getName());

            if (payment.getInvoice() != null) {
                assertNotNull(payment.getInvoice().getInvoiceNumber());
            }
        }

        // THEN
        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 detected! Expected 1 query but found: " + queryCount
        );
    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        Payment savedPayment = paymentRepository.save(
                new Payment(
                        preInvoice,
                        paymentType,
                        "email3@gmail.com",
                        4L,
                        LocalDateTime.now().minusDays(10),
                        new BigDecimal("100000.00"),
                        invoice
                )
        );

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        // WHEN
        Payment payment =
                paymentRepository.findById(savedPayment.getId())
                        .orElseThrow();

        assertNotNull(payment.getPreInvoice().getPreInvoiceNumber());
        assertNotNull(payment.getPaymentType().getName());

        if (payment.getInvoice() != null) {
            assertNotNull(payment.getInvoice().getInvoiceNumber());
        }

        // THEN
        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 detected! Expected 1 query but found: " + queryCount
        );
    }
}
