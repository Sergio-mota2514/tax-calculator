package com.nubank.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxCalculator {

    private static final GetTaxPercentage getTaxPercentage = new GetTaxPercentage();
    private static final GetTaxThreshould getTaxThreshould = new GetTaxThreshould();

    public BigDecimal calculateTax(BigDecimal profit, BigDecimal operationTotal) {
        if (operationTotal.compareTo(getTaxThreshould.getTaxThreshold()) <= 0) return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        return profit.multiply(getTaxPercentage.getTaxPercentage()).setScale(2, RoundingMode.HALF_UP);
    }
}