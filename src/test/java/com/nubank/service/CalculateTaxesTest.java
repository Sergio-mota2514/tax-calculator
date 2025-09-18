package com.nubank.service;

import com.nubank.dto.OperationDTO;
import com.nubank.dto.TaxPaidDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculateTaxesTest {

    private final CalculateTaxes calculateTaxes = new CalculateTaxes();

    @Test
    void testAllBuys_noTax() {
        OperationDTO[] operations = {
                new OperationDTO("buy", new BigDecimal("10.00"), 100),
                new OperationDTO("buy", new BigDecimal("20.00"), 50)
        };

        List<TaxPaidDTO> taxes = calculateTaxes.getTaxes(operations);

        for (TaxPaidDTO tax : taxes) {
            assertEquals(BigDecimal.ZERO.setScale(2), tax.getTax());
        }
    }

    @Test
    void testSellWithLoss_noTax() {
        OperationDTO[] operations = {
                new OperationDTO("buy", new BigDecimal("20.00"), 100),
                new OperationDTO("sell", new BigDecimal("10.00"), 50)  // venda com prejuízo
        };

        List<TaxPaidDTO> taxes = calculateTaxes.getTaxes(operations);

        assertEquals(2, taxes.size());
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(0).getTax()); // compra
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(1).getTax()); // venda com prejuízo
    }

    @Test
    void testSellWithProfitBelowThreshold_noTax() {
        OperationDTO[] operations = {
                new OperationDTO("buy", new BigDecimal("10.00"), 100),
                new OperationDTO("sell", new BigDecimal("11.00"), 100)  // lucro = 100 reais, valor venda = 1100 < 20000
        };

        List<TaxPaidDTO> taxes = calculateTaxes.getTaxes(operations);

        assertEquals(2, taxes.size());
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(0).getTax());
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(1).getTax()); // lucro abaixo do limite
    }

    @Test
    void testSellWithProfitAboveThreshold_taxApplied() {
        OperationDTO[] operations = {
                new OperationDTO("buy", new BigDecimal("10.00"), 3000),
                new OperationDTO("sell", new BigDecimal("15.00"), 3000)  // lucro = 15000, venda = 45000 > 20000
        };

        List<TaxPaidDTO> taxes = calculateTaxes.getTaxes(operations);

        assertEquals(2, taxes.size());
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(0).getTax());
        
        // lucro = (15-10)*3000 = 15000; imposto = 15000 * 0.2 = 3000.00
        assertEquals(new BigDecimal("3000.00"), taxes.get(1).getTax());
    }

    @Test
    void testMixedOperations_sequence() {
        OperationDTO[] operations = {
                new OperationDTO("buy", new BigDecimal("10.00"), 1000),
                new OperationDTO("buy", new BigDecimal("15.00"), 1000),
                new OperationDTO("sell", new BigDecimal("20.00"), 1500), // venda com lucro e acima do limite
                new OperationDTO("sell", new BigDecimal("15.00"), 500)   // venda com lucro, mas abaixo do limite de 20000
        };

        List<TaxPaidDTO> taxes = calculateTaxes.getTaxes(operations);

        assertEquals(4, taxes.size());

        // 1ª e 2ª compra sem imposto
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(0).getTax());
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(1).getTax());

        // calcular imposto da 3ª operação (venda)
        // custo médio = ((1000*10)+(1000*15))/2000 = 12.5
        // lucro = (20 - 12.5) * 1500 = 11250, venda total = 30000 > 20000 -> imposto
        BigDecimal expectedTax = new BigDecimal("11250").multiply(new BigDecimal("0.20")).setScale(2);
        assertEquals(expectedTax, taxes.get(2).getTax());

        // 4ª venda com lucro = (15 - 12.5) * 500 = 1250, venda = 7500 < 20000, imposto zero
        assertEquals(BigDecimal.ZERO.setScale(2), taxes.get(3).getTax());
    }
}
