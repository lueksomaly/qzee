package com.api.qzee.mapper;

import com.api.qzee.dto.response.QueueResponse;
import com.api.qzee.entity.QueueItem;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QueueMapper {
    QueueResponse toResponse(QueueItem queueItem);

    List<QueueResponse> toResponseList(List<QueueItem> queueItems);
}

