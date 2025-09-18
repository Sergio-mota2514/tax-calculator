package com.nubank.service;

import com.nubank.dto.OperationDTO;
import com.nubank.dto.TaxPaidDTO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CalculateTaxes {

    private final CalculateNewWeightedAveragePrice priceCalculator = new CalculateNewWeightedAveragePrice();
    private final ProfitCalculator profitCalculator = new ProfitCalculator();
    private final LossCalculator lossCalculator = new LossCalculator();
    private static final GetTaxThreshould getTaxThreshould = new GetTaxThreshould();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    public List<TaxPaidDTO> getTaxes(OperationDTO[] operations) {
        BigDecimal weightedAveragePrice = BigDecimal.ZERO;
        int numberOfShares = 0;
        BigDecimal accumulatedLoss = BigDecimal.ZERO;
        List<TaxPaidDTO> taxes = new ArrayList<>();

        for (OperationDTO op : operations) {
            if (op.getOperation().equals("buy")) {
                weightedAveragePrice = priceCalculator.calculateNewWeightedAveragePrice(weightedAveragePrice, numberOfShares, op);
                numberOfShares += op.getQuantity();
                taxes.add(new TaxPaidDTO(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)));
            } else {
                numberOfShares -= op.getQuantity();
                BigDecimal totalOperationValue = op.getUnitCost().multiply(BigDecimal.valueOf(op.getQuantity()));

                if (op.getUnitCost().compareTo(weightedAveragePrice) < 0) {
                    BigDecimal loss = lossCalculator.calculateLoss(op, weightedAveragePrice);
                    accumulatedLoss = accumulatedLoss.add(loss);
                    taxes.add(new TaxPaidDTO(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)));
                } else {
                    BigDecimal profit = profitCalculator.calculateProfit(op, weightedAveragePrice);

                    BigDecimal tax = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
                    if(totalOperationValue.compareTo(getTaxThreshould.getTaxThreshold()) > 0) {
                        BigDecimal adjustedProfit = profit.subtract(accumulatedLoss).max(BigDecimal.ZERO);
                        accumulatedLoss = accumulatedLoss.subtract(profit).max(BigDecimal.ZERO);
                        tax = taxCalculator.calculateTax(adjustedProfit, totalOperationValue);
                    }

                    taxes.add(new TaxPaidDTO(tax));
                }
            }
        }

        return taxes;
    }
}