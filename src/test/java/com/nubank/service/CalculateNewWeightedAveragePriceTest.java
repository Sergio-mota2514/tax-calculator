package com.nubank.service;

import com.nubank.dto.OperationDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculateNewWeightedAveragePriceTest {

    @Test
    void testCalculateNewWeightedAveragePrice_fromDocument() {
        CalculateNewWeightedAveragePrice calculator = new CalculateNewWeightedAveragePrice();

        BigDecimal currentPrice = new BigDecimal("20.00");
        int currentQuantity = 5;
        OperationDTO newBuy = new OperationDTO("buy", new BigDecimal("10.00"), 5);

        BigDecimal result = calculator.calculateNewWeightedAveragePrice(currentPrice, currentQuantity, newBuy);

        // ((5 x 20.00) + (5 x 10.00)) / (5 + 5) = 15.00
        assertEquals(new BigDecimal("15.00"), result);
    }

    @Test
    void testCalculateNewWeightedAveragePrice_basicScenario() {
        CalculateNewWeightedAveragePrice calculator = new CalculateNewWeightedAveragePrice();

        BigDecimal currentPrice = new BigDecimal("10.00");
        int currentQuantity = 100;
        OperationDTO newBuy = new OperationDTO("buy", new BigDecimal("20.00"), 100);

        BigDecimal result = calculator.calculateNewWeightedAveragePrice(currentPrice, currentQuantity, newBuy);

        // (100 * 10 + 100 * 20) / (100 + 100) = (1000 + 2000) / 200 = 3000 / 200 = 15.00
        assertEquals(new BigDecimal("15.00"), result);
    }

    @Test
    void testCalculateNewWeightedAveragePrice_rounding() {
        CalculateNewWeightedAveragePrice calculator = new CalculateNewWeightedAveragePrice();

        BigDecimal currentPrice = new BigDecimal("10.00");
        int currentQuantity = 3;
        OperationDTO newBuy = new OperationDTO("buy", new BigDecimal("20.00"), 1);

        BigDecimal result = calculator.calculateNewWeightedAveragePrice(currentPrice, currentQuantity, newBuy);

        // (3*10 + 1*20) / (3 + 1) = (30 + 20)/4 = 50/4 = 12.5
        assertEquals(new BigDecimal("12.50"), result);
    }

    @Test
    void testCalculateNewWeightedAveragePrice_zeroInitialShares() {
        CalculateNewWeightedAveragePrice calculator = new CalculateNewWeightedAveragePrice();

        BigDecimal currentPrice = BigDecimal.ZERO;
        int currentQuantity = 0;
        OperationDTO newBuy = new OperationDTO("buy", new BigDecimal("25.00"), 10);

        BigDecimal result = calculator.calculateNewWeightedAveragePrice(currentPrice, currentQuantity, newBuy);

        // 0*0 + 25*10 / 10 = 250 / 10 = 25.00
        assertEquals(new BigDecimal("25.00"), result);
    }
}
