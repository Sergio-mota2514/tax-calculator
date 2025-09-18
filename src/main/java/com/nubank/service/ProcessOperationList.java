package com.nubank.service;

import com.nubank.dto.OperationDTO;
import com.nubank.dto.TaxPaidDTO;

import java.util.ArrayList;
import java.util.List;

public class ProcessOperationList {

    private static final CalculateTaxes calculateTaxes = new CalculateTaxes();

    public List<List<TaxPaidDTO>> processOperationList(List<OperationDTO[]> operationsList) {

        List<List<TaxPaidDTO>> operationTaxesList = new ArrayList<>();

        operationsList.forEach(operations -> {
            operationTaxesList.add(calculateTaxes.getTaxes(operations));
        });

        return operationTaxesList;
    }
}
