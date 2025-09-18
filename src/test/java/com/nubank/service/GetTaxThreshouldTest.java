package com.nubank.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GetTaxThreshouldTest {

    @Test
    void shouldReturnCorrectTaxThreshold() {
        GetTaxThreshould getTaxThreshould = new GetTaxThreshould();
        BigDecimal expected = BigDecimal.valueOf(20000);

        BigDecimal actual = getTaxThreshould.getTaxThreshold();

        assertEquals(0, expected.compareTo(actual), "O limiar de isenção deve ser 20000");
    }
}