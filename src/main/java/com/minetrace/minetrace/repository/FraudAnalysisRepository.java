package com.minetrace.minetrace.repository;

import com.minetrace.minetrace.model.FraudAnalysis;
import com.minetrace.minetrace.model.MineralBatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudAnalysisRepository extends JpaRepository<FraudAnalysis, Long> {

    List<FraudAnalysis> findByBatch(MineralBatch batch);
}
