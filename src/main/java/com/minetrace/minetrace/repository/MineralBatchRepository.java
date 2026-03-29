package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.MineralBatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MineralBatchRepository extends JpaRepository<MineralBatch, Long> {

    Optional<MineralBatch> findByBatchNumber(String batchNumber);
}
