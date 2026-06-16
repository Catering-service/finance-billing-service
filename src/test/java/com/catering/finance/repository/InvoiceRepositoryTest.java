package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.PreInvoice;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Transactional
class InvoiceRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

    private PreInvoice preInvoice1;

    private PreInvoice preInvoice2;

    private String suffix;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);

        suffix = String.valueOf(System.nanoTime());

        preInvoice1 = preInvoiceRepository.save(new PreInvoice(
                101,
                "PRE-5001-" + suffix,
                "useremail@gmail.com",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(10),
                new BigDecimal("1500.00"),
                "PENDING"
        ));

        preInvoice2 = preInvoiceRepository.save(new PreInvoice(
                102,
                "PRE-5002-" + suffix,
                "useremail@gmail.com",
                "Event 1",
                "Client 1",
                "Client Address 1",
                LocalDateTime.now().plusHours(12),
                LocalDateTime.now().plusHours(2),
                LocalDateTime.now().plusHours(12),
                new BigDecimal("2200.00"),
                "PAID"
        ));
    }

//    @Test
//    void findAll_ShouldExecuteExactlyTwoQueries() {
//
//        // GIVEN
//        invoiceRepository.save(new Invoice(
//                "INV-001",
//                5L,
//                "email@gmail.com",
//                "Korporativna večera TechCorp",
//                preInvoice1,
//                LocalDateTime.now().plusDays(1),
//                LocalDateTime.now().plusDays(10),
//                new BigDecimal("1000.00"),
//                "PAID",
//                LocalDateTime.now().plusDays(30)
//        ));
//
//
//        invoiceRepository.save(new Invoice(
//                "Inv-1002",
//                5L,
//                "email@gmail.com",
//                "Korporativna večera TechCorp",
//                preInvoice2,
//                LocalDateTime.now().plusDays(2),
//                LocalDateTime.now().plusDays(12),
//                new BigDecimal("1000.00"),
//                "PAID"
//        ));
//
//        entityManager.flush();
//        entityManager.clear();
//
//        getHibernateStatistics().clear();
//
//        // WHEN
//        Page<Invoice> page =
//                invoiceRepository.findAll(PageRequest.of(0, 10));
//
//        for (Invoice invoice : page.getContent()) {
//
//            assertNotNull(
//                    invoice.getPreInvoice().getPreInvoiceNumber()
//            );
//
//            if (invoice.getPreInvoice() != null) {
//                assertNotNull(invoice.getPreInvoice().getPreInvoiceNumber());
//            }
//
//        }
//
//        // THEN
//        long queryCount =
//                getHibernateStatistics().getPrepareStatementCount();
//
//        assertEquals(
//                2, // Actual: 5
//                queryCount,
//                "N+1 detected! Expected 2 queries but found: " + queryCount
//        );
//    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        PreInvoice preInvoice3 = preInvoiceRepository.save(new PreInvoice(
                103,
                "PRE-5003-" + suffix,
                "useremail3@gmail.com",
                "Event 3",
                "Client 3",
                "Client Address 3",
                LocalDateTime.now().plusDays(20),
                LocalDateTime.now().plusHours(2),
                LocalDateTime.now().plusHours(12),
                new BigDecimal("1500.00"),
                "PENDING"
        ));

        Invoice invoice = invoiceRepository.save(new Invoice(
                "Inv-1003",
                5L,
                "email@gmail.com",
                "Korporativna večera TechCorp",
                preInvoice3,
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(15),
                new BigDecimal("1000.00"),
                "PAID"
        ));


        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        // WHEN
        Invoice invoice1 =
                invoiceRepository.findById(invoice.getId())
                        .orElseThrow();

        assertNotNull(invoice1.getPreInvoice().getPreInvoiceNumber());

        if (invoice1.getPreInvoice() != null) {
            assertNotNull(invoice1.getPreInvoice().getPreInvoiceNumber());
        }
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