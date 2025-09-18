package com.nubank.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaxCalculatorTest {

    private final TaxCalculator taxCalculator = new TaxCalculator();

    @Test
    void shouldReturnZeroTaxWhenOperationTotalIsBelowThreshold() {

        BigDecimal profit = new BigDecimal("1000.00");
        BigDecimal operationTotal = new BigDecimal("19999.99");

        BigDecimal tax = taxCalculator.calculateTax(profit, operationTotal);

        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), tax, "Imposto deve ser zero para vendas abaixo do threshold");
    }

    @Test
    void shouldReturnCorrectTaxWhenOperationTotalIsAboveThreshold() {

        BigDecimal profit = new BigDecimal("1000.00");
        BigDecimal operationTotal = new BigDecimal("25000.00");
        BigDecimal expectedTax = new BigDecimal("200.00");

        BigDecimal tax = taxCalculator.calculateTax(profit, operationTotal);

        assertEquals(0, expectedTax.compareTo(tax), "Imposto deve ser 20% do lucro");
    }

    @Test
    void shouldReturnZeroTaxWhenProfitIsZero() {

        BigDecimal profit = BigDecimal.ZERO;
        BigDecimal operationTotal = new BigDecimal("25000.00");

        BigDecimal tax = taxCalculator.calculateTax(profit, operationTotal);

        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), tax, "Imposto deve ser zero com lucro zero");
    }
}
