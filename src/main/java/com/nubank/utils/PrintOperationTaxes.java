package com.nubank.utils;

import com.nubank.dto.TaxPaidDTO;

import java.util.List;

public class PrintOperationTaxes {

    public void printOperationTaxes(List<List<TaxPaidDTO>> operationTaxesList) {

        // Apresentação dos dados.
        operationTaxesList.forEach(operationTaxes -> {
            System.out.println(operationTaxes.toString());
        });
    }
}
