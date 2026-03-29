package com.minetrace.minetrace.dto.response;

import com.minetrace.minetrace.enums.RiskLevel;

public class FraudAnalysisResponse {

    private Long id;
    private RiskLevel riskLevel;
    private String findings;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
