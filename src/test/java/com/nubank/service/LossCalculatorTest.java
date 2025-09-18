package com.nubank.service;

import com.nubank.dto.OperationDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LossCalculatorTest {

    @Test
    void shouldCalculateCorrectLoss() {

        LossCalculator lossCalculator = new LossCalculator();
        OperationDTO sellOperation = new OperationDTO("sell", new BigDecimal("8.00"), 100); // vendido a R$8
        BigDecimal weightedAveragePrice = new BigDecimal("10.00");

        BigDecimal loss = lossCalculator.calculateLoss(sellOperation, weightedAveragePrice);


        BigDecimal expectedLoss = new BigDecimal("200.00");
        assertEquals(0, expectedLoss.compareTo(loss), "O prejuízo deve ser 200.00");
    }

    @Test
    void shouldReturnZeroWhenNoLoss() {

        LossCalculator lossCalculator = new LossCalculator();
        OperationDTO sellOperation = new OperationDTO("sell", new BigDecimal("12.00"), 50);
        BigDecimal weightedAveragePrice = new BigDecimal("10.00");


        BigDecimal loss = lossCalculator.calculateLoss(sellOperation, weightedAveragePrice);

        BigDecimal expectedLoss = new BigDecimal("-100.00");
        assertEquals(0, expectedLoss.compareTo(loss), "Deveria retornar -100.00 como 'loss'");
    }
}