package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.MineralBatch;
import com.minetrace.minetrace.model.VerificationLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationLogRepository extends JpaRepository<VerificationLog, Long> {

    List<VerificationLog> findByBatch(MineralBatch batch);
}
