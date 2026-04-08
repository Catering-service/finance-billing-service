package com.catering.finance.seed;


import com.catering.finance.model.Invoice;
import com.catering.finance.model.Payment;
import com.catering.finance.model.PaymentType;
import com.catering.finance.model.PreInvoice;
import com.catering.finance.repository.InvoiceRepository;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner seedData(
            PreInvoiceRepository preInvoiceRepository,
            PaymentTypeRepository paymentTypeRepository,
            PaymentRepository paymentRepository,
            InvoiceRepository invoiceRepository
    ) {
        return args -> {

            if (preInvoiceRepository.count() > 0) {
                return;
            }

            // PaymentType
            PaymentType cash = paymentTypeRepository.save(
                    PaymentType.builder().paymentType("Cash").build()
            );

            PaymentType card = paymentTypeRepository.save(
                    PaymentType.builder().paymentType("Card").build()
            );

            // Invoice
            Invoice invoice1 = invoiceRepository.save(
                    Invoice.builder()
                            .invoiceNumber("INV-1001")
                            .issueDate(LocalDateTime.now().minusDays(5))
                            .paymentDue(LocalDateTime.now().plusDays(25))
                            .build()
            );

            Invoice invoice2 = invoiceRepository.save(
                    Invoice.builder()
                            .invoiceNumber("INV-1002")
                            .issueDate(LocalDateTime.now().minusDays(3))
                            .paymentDue(LocalDateTime.now().plusDays(27))
                            .build()
            );

            // PreInvoice
            PreInvoice preInvoice1 = preInvoiceRepository.save(
                    PreInvoice.builder()
                            .eventId(101)
                            .preInvoiceNumber("PRE-5001")
                            .issueDate(LocalDateTime.now().minusDays(6))
                            .validUntil(LocalDateTime.now().plusDays(10))
                            .totalPrice(new BigDecimal("1500.00"))
                            .status("PENDING")
                            .build()
            );

            PreInvoice preInvoice2 = preInvoiceRepository.save(
                    PreInvoice.builder()
                            .eventId(102)
                            .preInvoiceNumber("PRE-5002")
                            .issueDate(LocalDateTime.now().minusDays(4))
                            .validUntil(LocalDateTime.now().plusDays(12))
                            .totalPrice(new BigDecimal("2200.00"))
                            .status("PAID")
                            .build()
            );

            // Payments
            paymentRepository.save(
                    Payment.builder()
                            .preInvoice(preInvoice1)
                            .paymentType(cash)
                            .paymentExecutor("Marko")
                            .date(LocalDateTime.now().minusDays(5))
                            .price(new BigDecimal("1500.00"))
                            .paid(false)
                            .invoice(invoice1)
                            .build()
            );

            paymentRepository.save(
                    Payment.builder()
                            .preInvoice(preInvoice2)
                            .paymentType(card)
                            .paymentExecutor("Amra")
                            .date(LocalDateTime.now().minusDays(2))
                            .price(new BigDecimal("2200.00"))
                            .paid(true)
                            .invoice(invoice2)
                            .build()
            );
        };
    }
}