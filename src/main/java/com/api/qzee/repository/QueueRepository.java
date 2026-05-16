package com.api.qzee.repository;

import com.api.qzee.entity.QueueItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QueueRepository extends JpaRepository<QueueItem, Long> {
}

