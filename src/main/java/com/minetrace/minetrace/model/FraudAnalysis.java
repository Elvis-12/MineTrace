package com.minetrace.minetrace.model;

import com.minetrace.minetrace.enums.RiskLevel;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "fraud_analyses")
public class FraudAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "batch_id")
    private MineralBatch batch;

    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;

    private String findings;

    private OffsetDateTime analyzedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MineralBatch getBatch() {
        return batch;
    }

    public void setBatch(MineralBatch batch) {
        this.batch = batch;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(RiskLevel riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getFindings() {
        return findings;
    }

    public void setFindings(String findings) {
        this.findings = findings;
    }

    public OffsetDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(OffsetDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }
}
