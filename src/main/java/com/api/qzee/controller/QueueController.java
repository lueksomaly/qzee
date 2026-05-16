package com.api.qzee.controller;

import com.api.qzee.config.PathConfig;
import com.api.qzee.constant.ErrorCode;
import com.api.qzee.dto.response.BaseResponse;
import com.api.qzee.dto.response.QueueResponse;
import com.api.qzee.service.QueueService;
import com.api.qzee.util.ResponseUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(PathConfig.QUEUES_API)
@RequiredArgsConstructor
public class QueueController {

    private final QueueService queueService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<QueueResponse>>> getAll() {
        List<QueueResponse> queueList = queueService.getAll();
        BaseResponse<List<QueueResponse>> response = ResponseUtil.success(
                HttpStatus.OK,
                ErrorCode.QUEUE_LIST.getMessage(),
                ErrorCode.QUEUE_LIST.getCode(), queueList);
        return ResponseEntity.ok(response);
    }
}