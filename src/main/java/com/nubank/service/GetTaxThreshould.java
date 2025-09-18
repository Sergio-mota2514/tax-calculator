package com.nubank.service;

import java.math.BigDecimal;

public class GetTaxThreshould {

    private static final BigDecimal TAX_THRESHOLD = BigDecimal.valueOf(20000);

    public BigDecimal getTaxThreshold() {
        return TAX_THRESHOLD;
    }
}
