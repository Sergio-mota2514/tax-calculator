package com.nubank.service;

import java.math.BigDecimal;

public class GetTaxPercentage {

    private static final BigDecimal TAX_PERCENTAGE = BigDecimal.valueOf(0.20);

    public BigDecimal getTaxPercentage() {
        return TAX_PERCENTAGE;
    }
}
