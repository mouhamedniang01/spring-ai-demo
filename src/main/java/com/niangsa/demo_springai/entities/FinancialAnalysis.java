package com.niangsa.demo_springai.entities;

import java.util.List;

// 1. Définis la forme attendue
public record FinancialAnalysis(
        String company,
        String sector,
        String summary,
        double revenue,
        double netIncome,
        double marketCap,
        List<String> keyRisks
) {}