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

import static org.junit.jupiter.api.Assertions.*;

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

    private PreInvoice preInvoice1;
    private PreInvoice preInvoice2;
    private PaymentType paymentType;
    private Invoice invoice1;
    private Invoice invoice2;
    private String suffix;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);

        suffix = String.valueOf(System.nanoTime());

        preInvoice1 = preInvoiceRepository.save(new PreInvoice(
                1,
                "PRE-PAY-1-" + suffix,
                "useremail1@gmail.com",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1000.00"),
                "PENDING"
        ));

        preInvoice2 = preInvoiceRepository.save(new PreInvoice(
                2,
                "PRE-PAY-2-" + suffix,
                "useremail2@gmail.com",
                "Event 2",
                "Client 2",
                "Client Address 2",
                LocalDateTime.now().plusHours(14),
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(11),
                new BigDecimal("2000.00"),
                "PENDING"
        ));

        paymentType = paymentTypeRepository.save(
                new PaymentType("payment type " + suffix)
        );

        invoice1 = invoiceRepository.save(new Invoice(
                "INV-PAY-1-" + suffix,
                5L,
                "email2@gmail.com",
                "Korporativna večera TechCorp",
                preInvoice1,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1000.00"),
                "PENDING",
                LocalDateTime.now().plusDays(15)
        ));

        invoice2 = invoiceRepository.save(new Invoice(
                "INV-PAY-2-" + suffix,
                6L,
                "email3@gmail.com",
                "Korporativna večera TechCorp 2",
                preInvoice2,
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(12),
                new BigDecimal("2000.00"),
                "PENDING",
                LocalDateTime.now().plusDays(16)
        ));
    }

    @Test
    void findAll_ShouldNotCauseNPlusOneQueries() {
        paymentRepository.save(new Payment(
                preInvoice1,
                paymentType,
                "email1@gmail.com",
                5L,
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                invoice1
        ));

        paymentRepository.save(new Payment(
                preInvoice2,
                paymentType,
                "email2@email.com",
                3L,
                LocalDateTime.now().minusDays(5),
                new BigDecimal("200000.00"),
                invoice2
        ));

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        Page<Payment> paymentPage =
                paymentRepository.findAll(PageRequest.of(0, 10));

        for (Payment payment : paymentPage.getContent()) {
            assertNotNull(payment.getPreInvoice().getPreInvoiceNumber());
            assertNotNull(payment.getPaymentType().getName());

            if (payment.getInvoice() != null) {
                assertNotNull(payment.getInvoice().getInvoiceNumber());
            }
        }

        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertTrue(
                queryCount <= 2,
                "N+1 detected! Expected at most 2 queries but found: " + queryCount
        );
    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {
        Payment savedPayment = paymentRepository.save(new Payment(
                preInvoice1,
                paymentType,
                "email3@gmail.com",
                4L,
                LocalDateTime.now().minusDays(10),
                new BigDecimal("100000.00"),
                invoice1
        ));

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        Payment payment =
                paymentRepository.findById(savedPayment.getId())
                        .orElseThrow();

        assertNotNull(payment.getPreInvoice().getPreInvoiceNumber());
        assertNotNull(payment.getPaymentType().getName());

        if (payment.getInvoice() != null) {
            assertNotNull(payment.getInvoice().getInvoiceNumber());
        }

        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 detected! Expected 1 query but found: " + queryCount
        );
    }
}