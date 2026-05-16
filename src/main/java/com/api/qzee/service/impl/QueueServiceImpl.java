package com.api.qzee.service.impl;

import com.api.qzee.dto.response.QueueResponse;
import com.api.qzee.entity.QueueItem;
import com.api.qzee.mapper.QueueMapper;
import com.api.qzee.repository.QueueRepository;
import com.api.qzee.service.QueueService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QueueServiceImpl implements QueueService {

    private final QueueRepository queueRepository;
    private final QueueMapper queueMapper;

    @Override
    public List<QueueResponse> getAll() {
        List<QueueItem> queueItems = queueRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        return queueMapper.toResponseList(queueItems);
    }
}

