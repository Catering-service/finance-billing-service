package com.catering.finance.repository;

import com.catering.finance.BaseIntegrationTest;
import com.catering.finance.model.entity.ItemType;
import com.catering.finance.model.entity.PreInvoice;
import com.catering.finance.model.entity.PreInvoiceItem;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@Transactional
class PreInvoiceItemRepositoryTest extends BaseIntegrationTest {

    @Autowired
    private PreInvoiceItemRepository preInvoiceItemRepository;

    @Autowired
    private PreInvoiceRepository preInvoiceRepository;

    @Autowired
    private ItemTypeRepository itemTypeRepository;

    @Autowired
    private EntityManager entityManager;

    private PreInvoice preInvoice;
    private ItemType itemType;

    @BeforeEach
    void setUp() {
        getHibernateStatistics().clear();
        getHibernateStatistics().setStatisticsEnabled(true);

        preInvoice = preInvoiceRepository.save(
                new PreInvoice(
                        1,
                        "INV-001",
                        "useremail@gmail.com",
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

        itemType = itemTypeRepository.save(
                new ItemType("Item type", new BigDecimal(2500), "Catering")
        );
    }

    @Test
    void findAll_ShouldExecuteExactlyTwoQueries() {

        // GIVEN
        preInvoiceItemRepository.save(
                new PreInvoiceItem(
                        preInvoice,
                        "Description 1",
                        itemType,
                        12,
                        new BigDecimal("1000"),
                        new BigDecimal("12000")
                )
        );

        preInvoiceItemRepository.save(
                new PreInvoiceItem(
                        preInvoice,
                        "Description 2",
                        itemType,
                        5,
                        new BigDecimal("500"),
                        new BigDecimal("2500")
                )
        );

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        // WHEN
        Page<PreInvoiceItem> page =
                preInvoiceItemRepository.findAll(PageRequest.of(0, 10));

        for (PreInvoiceItem item : page.getContent()) {

            assertNotNull(
                    item.getPreInvoice().getPreInvoiceNumber()
            );

            assertNotNull(
                    item.getItemType().getName()
            );
        }

        // THEN
        long queryCount =
                getHibernateStatistics().getPrepareStatementCount();

        assertEquals(
                1,
                queryCount,
                "N+1 detected! Expected  query but found: " + queryCount
        );
    }

    @Test
    void findById_ShouldExecuteExactlyOneQuery() {

        // GIVEN
        PreInvoiceItem savedItem =
                preInvoiceItemRepository.save(
                        new PreInvoiceItem(
                                preInvoice,
                                "Description",
                                itemType,
                                12,
                                new BigDecimal("1000"),
                                new BigDecimal("12000")
                        )
                );

        entityManager.flush();
        entityManager.clear();

        getHibernateStatistics().clear();

        // WHEN
        PreInvoiceItem item =
                preInvoiceItemRepository.findById(savedItem.getId())
                        .orElseThrow();

        assertNotNull(
                item.getPreInvoice().getPreInvoiceNumber()
        );

        assertNotNull(
                item.getItemType().getName()
        );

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
