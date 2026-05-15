package com.catering.finance.service;

import com.catering.finance.exception.ResourceNotFoundException;
import com.catering.finance.mapper.PaymentTypeMapper;
import com.catering.finance.model.dto.PaymentTypeRequestDTO;
import com.catering.finance.model.dto.PaymentTypeResponseDTO;
import com.catering.finance.model.entity.PaymentType;
import com.catering.finance.repository.PaymentTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class PaymentTypeServiceTest {
    @Mock
    private PaymentTypeRepository paymentTypeRepository;

    @Mock
    private PaymentTypeMapper paymentTypeMapper;

    @InjectMocks
    private PaymentTypeService paymentTypeService;

    private PaymentType paymentType;
    private PaymentTypeRequestDTO requestDTO;
    private PaymentTypeResponseDTO responseDTO;


    @BeforeEach
    void setUp() {

        paymentType = new PaymentType();
        paymentType.setId(1);
        paymentType.setPaymentType("New payment type");

        requestDTO = new PaymentTypeRequestDTO("New payment type");

        responseDTO = new PaymentTypeResponseDTO(30, "New payment type");
    }

    @Test
    void getAll_ShouldReturnPage() {

        // GIVEN
        PaymentType paymentType2 = new PaymentType();
        paymentType2.setId(2);

        List<PaymentType> paymentTypes = List.of(paymentType, paymentType2);

        when(paymentTypeRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(paymentTypes));

        when(paymentTypeMapper.toResponseDTO(paymentType))
                .thenReturn(responseDTO);

        when(paymentTypeMapper.toResponseDTO(paymentType2))
                .thenReturn(new PaymentTypeResponseDTO(40, "New payment type"));

        // WHEN
        Page<PaymentTypeResponseDTO> result =
                paymentTypeService.getAllPaymentTypes(0, 10, "id", "ASC");

        // THEN
        assertEquals(2, result.getContent().size());

        verify(paymentTypeRepository).findAll(any(Pageable.class));
    }

    @Test
    void getById_ShouldReturnInvoiceDTO() {

        // GIVEN
        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.of(paymentType));

        when(paymentTypeMapper.toResponseDTO(paymentType))
                .thenReturn(responseDTO);

        // WHEN
        PaymentTypeResponseDTO result = paymentTypeService.getPaymentTypeById(1);

        // THEN
        assertNotNull(result);
        assertEquals("New payment type", result.getPaymentType());

        verify(paymentTypeRepository, times(1)).findById(1);
    }

    @Test
    void getById_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentTypeService.getPaymentTypeById(1));

        assertEquals(
                "Payment type not found with id: 1",
                exception.getMessage()
        );
    }

    @Test
    void create_ShouldReturnSavedInvoiceDTO() {

        // GIVEN
        when(paymentTypeMapper.toEntity(any(PaymentTypeRequestDTO.class)))
                .thenReturn(paymentType);

        when(paymentTypeRepository.save(any(PaymentType.class)))
                .thenReturn(paymentType);

        when(paymentTypeMapper.toResponseDTO(any(PaymentType.class)))
                .thenReturn(responseDTO);

        // WHEN
        PaymentTypeResponseDTO result =
                paymentTypeService.createPaymentType(requestDTO);

        // THEN
        assertNotNull(result);
        assertEquals("New payment type", result.getPaymentType());

        verify(paymentTypeRepository).save(any(PaymentType.class));
    }

    @Test
    void update_ShouldReturnUpdatedDTO() {

        // GIVEN
        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.of(paymentType));

        when(paymentTypeMapper.toResponseDTO(any(PaymentType.class)))
                .thenReturn(responseDTO);

        // WHEN
        PaymentTypeResponseDTO result =
                paymentTypeService.updatePaymentType(1, requestDTO);

        // THEN
        assertNotNull(result);

        verify(paymentTypeRepository).findById(1);
        verify(paymentTypeMapper).updateEntityFromDto(requestDTO, paymentType);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(paymentTypeRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        ResourceNotFoundException exception =
                assertThrows(ResourceNotFoundException.class,
                        () -> paymentTypeService.updatePaymentType(99, requestDTO));

        assertEquals(
                "Cannot update. Payment type not found with id: 99",
                exception.getMessage()
        );

        verify(paymentTypeMapper, never())
                .updateEntityFromDto(any(), any());
    }

    @Test
    void delete_ShouldCallDelete() {

        // GIVEN
        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.of(paymentType));

        doNothing().when(paymentTypeRepository).delete(paymentType);

        // WHEN
        paymentTypeService.deletePaymentType(1);

        // THEN
        verify(paymentTypeRepository, times(1))
                .delete(paymentType);
    }

    @Test
    void delete_WhenNotExists_ShouldThrowException() {

        // GIVEN
        when(paymentTypeRepository.findById(1))
                .thenReturn(Optional.empty());

        // WHEN & THEN
        assertThrows(ResourceNotFoundException.class,
                () -> paymentTypeService.deletePaymentType(1));

        verify(paymentTypeRepository, never())
                .delete(any(PaymentType.class));
    }
}
