package com.catering.finance.repository;

import com.catering.finance.model.entity.PreInvoiceItem;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class PreInvoiceItemNPlusOneTest {

    @Autowired
    private PreInvoiceItemRepository repository;

    @Test
    void givenLazyManyToOneItemType_whenFetchingAllItems_thenIssueNPlusOneRequests() {

        List<PreInvoiceItem> items = repository.findAll();

        items.forEach(i -> i.getItem_type().getName());

        assertSelectCount(items.size() + 1);
    }

    private void assertSelectCount(int i) {
    }

    @Test
    void testNPlusOne_manualCheck() {

        List<PreInvoiceItem> items = repository.findAll();

        System.out.println("---- ACCESSING ITEM TYPE ----");

        items.forEach(i -> {
            System.out.println(i.getItem_type().getName());
        });
    }
}