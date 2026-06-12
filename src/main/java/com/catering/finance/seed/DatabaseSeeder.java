package com.catering.finance.seed;


import com.catering.finance.model.entity.Invoice;
import com.catering.finance.model.entity.Payment;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.model.entity.PreInvoiceItem;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.repository.InvoiceRepository;
import com.catering.finance.repository.PaymentRepository;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.PreInvoiceRepository;
import com.catering.finance.repository.PreInvoiceItemRepository;
import com.catering.finance.repository.ItemTypeRepository;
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
            InvoiceRepository invoiceRepository,
            PreInvoiceItemRepository preInvoiceItemRepository,
            ItemTypeRepository itemTypeRepository
    ) {
        return args -> {

            if (preInvoiceRepository.count() > 0) {
                return;
            }

            // PaymentType
            PaymentType cash = paymentTypeRepository.save(new PaymentType("pouzece"));
            PaymentType card = paymentTypeRepository.save(new PaymentType("kartica"));
            PaymentType invoice = paymentTypeRepository.save(new PaymentType("faktura"));


            // Item Types
            ItemType menu = itemTypeRepository.save(new ItemType("menu"));
            ItemType partner = itemTypeRepository.save(new ItemType("partner"));
            ItemType additional = itemTypeRepository.save(new ItemType("additional"));

            // PreInvoice
            PreInvoice preInvoice1 = preInvoiceRepository.save(new PreInvoice(
                    101,
                    "PRE-5001",
                    "useremail@gmail.com",
                    "Event 1",
                    "Client 1",
                    "Client Address 1",
                    LocalDateTime.now().plusDays(20),
                    LocalDateTime.now().plusDays(1),
                    LocalDateTime.now().plusDays(10),
                    new BigDecimal("1500.00"),
                    "PENDING"
            ));

            PreInvoice preInvoice2 = preInvoiceRepository.save(new PreInvoice(
                    102,
                    "PRE-5002",
                    "useremail@gmail.com",
                    "Event 1",
                    "Client 1",
                    "Client Address 1",
                    LocalDateTime.now().plusDays(20),
                    LocalDateTime.now().plusHours(2),
                    LocalDateTime.now().plusHours(12),
                    new BigDecimal("2200.00"),
                    "PAID"
            ));

            // PreInvoice Items for preInvoice1
            PreInvoiceItem preInvoiceItem1 = preInvoiceItemRepository.save(new PreInvoiceItem(
                    preInvoice1,
                    "Wedding Menu",
                    menu,
                    100,
                    new BigDecimal("10.00"),
                    new BigDecimal("1000.00")
            ));

            PreInvoiceItem preInvoiceItem2 = preInvoiceItemRepository.save(new PreInvoiceItem(
                    preInvoice1,
                    "DJ Service",
                    partner,
                    1,
                    new BigDecimal("500.00"),
                    new BigDecimal("500.00")
            ));


            // PreInvoice Items for preInvoice2
            PreInvoiceItem preInvoiceItem3 = preInvoiceItemRepository.save(new PreInvoiceItem(
                    preInvoice2,
                    "Corporate Menu",
                    menu,
                    150,
                    new BigDecimal("10.00"),
                    new BigDecimal("1500.00")
            ));

            PreInvoiceItem preInvoiceItem4 = preInvoiceItemRepository.save(new PreInvoiceItem(
                    preInvoice2,
                    "Decoration",
                    additional,
                    1,
                    new BigDecimal("700.00"),
                    new BigDecimal("700.00")
            ));

            // Invoice
            Invoice invoice1 = invoiceRepository.save(new Invoice(
                    "INV-2025-001",
                    5L,
                    "email@gmail.com",
                    "Korporativna večera TechCorp",
                    preInvoice1,
                    LocalDateTime.now().minusDays(5),
                    LocalDateTime.now().plusDays(25),
                    new BigDecimal("1000.00"),
                    "PAID",
                    LocalDateTime.now().plusDays(10)
            ));


            Invoice invoice2 = invoiceRepository.save(new Invoice(
                    "INV-2025-002",
                    5L,
                    "email@gmail.com",
                    "Korporativna večera TechCorp",
                    preInvoice2,
                    LocalDateTime.now().plusDays(2),
                    LocalDateTime.now().plusDays(27),
                    new BigDecimal("3200.00"),
                    "PENDING"
            ));

            // Payments
            Payment payment = paymentRepository.save(new Payment(
                    preInvoice1,
                    cash,
                    "marko@mail.com",
                    10L,
                    LocalDateTime.now().minusDays(5),
                    new BigDecimal("1500.00"),
                    invoice1
            ));

            Payment payment2 = paymentRepository.save(new Payment(
                    preInvoice2,
                    card,
                    "amra@mail.com",
                    11L,
                    LocalDateTime.now().minusDays(2),
                    new BigDecimal("2200.00"),
                    invoice2
            ));
        };
    }
}