package com.catering.finance.seed;


import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.repository.PaymentTypeRepository;
import com.catering.finance.repository.ItemTypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner seedData(
            PaymentTypeRepository paymentTypeRepository,
            ItemTypeRepository itemTypeRepository
    ) {
        return args -> {

            if (paymentTypeRepository.count() > 0) {
                return;
            }

            // PaymentType
            PaymentType cash = paymentTypeRepository.save(new PaymentType("pouzece"));
            PaymentType card = paymentTypeRepository.save(new PaymentType("kartica"));
            PaymentType invoice = paymentTypeRepository.save(new PaymentType("faktura"));


            // Item Types
            ItemType basic = itemTypeRepository.save(new ItemType("Catering - osnovni paket", new BigDecimal(2500), "Catering"));
            ItemType premium = itemTypeRepository.save(new ItemType("Catering - premium paket", new BigDecimal(4500), "Catering"));
            ItemType decoration = itemTypeRepository.save(new ItemType("Dekoracija sale", new BigDecimal(500), "Dekoracija"));
            ItemType photo_video = itemTypeRepository.save(new ItemType("Foto i video", new BigDecimal(800), "Fotografija"));
            ItemType dj = itemTypeRepository.save(new ItemType("DJ usluga", new BigDecimal(600), "Muzika"));
            ItemType band = itemTypeRepository.save(new ItemType("Live band", new BigDecimal(1200), "Muzika"));
            ItemType photo_cabine = itemTypeRepository.save(new ItemType("Foto kabina", new BigDecimal(350), "Zabava"));
            ItemType transport = itemTypeRepository.save(new ItemType("Transport opreme", new BigDecimal(200), "Transport"));
        };
    }
}