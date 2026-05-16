package com.api.qzee.service;

import com.api.qzee.dto.response.QueueResponse;
import java.util.List;

public interface QueueService {
    List<QueueResponse> getAll();
}

