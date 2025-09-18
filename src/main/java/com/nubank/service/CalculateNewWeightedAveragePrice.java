package com.nubank.service;

import com.nubank.dto.OperationDTO;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateNewWeightedAveragePrice {

    public BigDecimal calculateNewWeightedAveragePrice(BigDecimal currentWeightedAveragePrice,
                                                        int currentNumberOfShares,
                                                        OperationDTO operation) {
        // Cálculo de preço médio ponderado
        return BigDecimal.valueOf(currentNumberOfShares).multiply(currentWeightedAveragePrice).add(
                        operation.getUnitCost().multiply(BigDecimal.valueOf(operation.getQuantity())))
                .divide(BigDecimal.valueOf(currentNumberOfShares + operation.getQuantity()), RoundingMode.HALF_UP);
    }
}
