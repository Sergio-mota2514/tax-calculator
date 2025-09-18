package com.nubank.service;

import com.nubank.dto.OperationDTO;

import java.math.BigDecimal;

public class ProfitCalculator {

    public BigDecimal calculateProfit(OperationDTO operation, BigDecimal weightedAveragePrice) {
        return operation.getUnitCost().subtract(weightedAveragePrice)
                .multiply(BigDecimal.valueOf(operation.getQuantity()));
    }
}