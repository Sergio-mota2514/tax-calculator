package com.nubank.dto;

import java.math.BigDecimal;

public class TaxPaidDTO {

    BigDecimal tax;

    public TaxPaidDTO() {
    }

    public TaxPaidDTO(BigDecimal tax) {
        this.tax = tax;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public void setTax(BigDecimal tax) {
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "{" +
                "\"tax\":" + tax +
                '}';
    }
}
