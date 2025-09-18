package com.nubank.service;

import com.nubank.dto.OperationDTO;

import java.math.BigDecimal;

public class LossCalculator {

    public BigDecimal calculateLoss(OperationDTO operation, BigDecimal weightedAveragePrice) {
        return weightedAveragePrice.subtract(operation.getUnitCost())
                .multiply(BigDecimal.valueOf(operation.getQuantity()));
    }
}