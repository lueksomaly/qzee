package com.api.qzee.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.api.qzee.dto.response.QueueResponse;
import com.api.qzee.entity.QueueItem;
import com.api.qzee.mapper.QueueMapper;
import com.api.qzee.repository.QueueRepository;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

@ExtendWith(MockitoExtension.class)
class QueueServiceImplTest {

    @Mock
    private QueueRepository queueRepository;

    @Mock
    private QueueMapper queueMapper;

    @InjectMocks
    private QueueServiceImpl queueService;

    @Test
    void getAll_returnsMappedQueueList() {
        List<QueueItem> entities = List.of(QueueItem.builder()
                .id(1L)
                .ticketNumber("A001")
                .customerName("John")
                .serviceType("PAYMENT")
                .status("WAITING")
                .createdAt(Instant.parse("2026-05-13T10:15:30Z"))
                .build());

        List<QueueResponse> expected = List.of(QueueResponse.builder()
                .id(1L)
                .ticketNumber("A001")
                .customerName("John")
                .serviceType("PAYMENT")
                .status("WAITING")
                .createdAt(Instant.parse("2026-05-13T10:15:30Z"))
                .build());

        when(queueRepository.findAll(any(Sort.class))).thenReturn(entities);
        when(queueMapper.toResponseList(entities)).thenReturn(expected);

        List<QueueResponse> result = queueService.getAll();

        assertEquals(1, result.size());
        assertEquals("A001", result.get(0).getTicketNumber());
        verify(queueRepository).findAll(any(Sort.class));
        verify(queueMapper).toResponseList(entities);
    }
}

