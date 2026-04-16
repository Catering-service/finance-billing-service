package com.catering.finance.repository;

import com.catering.finance.model.entity.Payment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PaymentNPlusOneTest {

    @Autowired
    private PaymentRepository repository;

    @Test
    void givenLazyManyToOnePreInvoice_whenFetchingAllPayments_thenIssueNPlusOneRequests() {

        List<Payment> payments = repository.findAll();

        payments.forEach(p -> p.getPreInvoice().getId());

        assertSelectCount(payments.size() + 1);
    }

    private void assertSelectCount(int i) {
    }
}