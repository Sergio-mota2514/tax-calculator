package com.nubank.service;

import com.nubank.dto.OperationDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProfitCalculatorTest {

    private final ProfitCalculator profitCalculator = new ProfitCalculator();

    @Test
    void shouldCalculateCorrectProfit() {

        OperationDTO operation = new OperationDTO("sell", new BigDecimal("15.00"), 100);
        BigDecimal weightedAveragePrice = new BigDecimal("10.00");

        BigDecimal profit = profitCalculator.calculateProfit(operation, weightedAveragePrice);

        BigDecimal expectedProfit = new BigDecimal("500.00");
        assertEquals(0, expectedProfit.compareTo(profit), "Lucro deve ser 500.00");
    }

    @Test
    void shouldReturnZeroWhenNoProfit() {

        OperationDTO operation = new OperationDTO("sell", new BigDecimal("10.00"), 50);
        BigDecimal weightedAveragePrice = new BigDecimal("10.00");

        BigDecimal profit = profitCalculator.calculateProfit(operation, weightedAveragePrice);

        BigDecimal expectedProfit = BigDecimal.ZERO;
        assertEquals(0, expectedProfit.compareTo(profit), "Lucro deve ser 0.00");
    }

    @Test
    void shouldReturnNegativeWhenThereIsLoss() {

        OperationDTO operation = new OperationDTO("sell", new BigDecimal("8.00"), 30);
        BigDecimal weightedAveragePrice = new BigDecimal("10.00");

        BigDecimal profit = profitCalculator.calculateProfit(operation, weightedAveragePrice);

        BigDecimal expectedProfit = new BigDecimal("-60.00");
        assertEquals(0, expectedProfit.compareTo(profit), "Lucro deve ser -60.00 (na verdade é prejuízo)");
    }
}
