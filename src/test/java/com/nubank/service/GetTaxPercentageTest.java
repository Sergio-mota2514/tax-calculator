package com.nubank.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GetTaxPercentageTest {

    @Test
    void shouldReturnCorrectTaxPercentage() {
        GetTaxPercentage getTaxPercentage = new GetTaxPercentage();
        BigDecimal expected = BigDecimal.valueOf(0.20);

        BigDecimal actual = getTaxPercentage.getTaxPercentage();

        assertEquals(0, expected.compareTo(actual), "A porcentagem de imposto deve ser 0.20");
    }
}