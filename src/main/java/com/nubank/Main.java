package com.nubank;

import com.nubank.dto.OperationDTO;
import com.nubank.dto.TaxPaidDTO;
import com.nubank.utils.GetOperationsToProcess;
import com.nubank.utils.PrintOperationTaxes;
import com.nubank.service.ProcessOperationList;

import java.util.List;

public class Main {

    private static final GetOperationsToProcess getOperationsToProcess = new GetOperationsToProcess();

    private static final ProcessOperationList processOperationList = new ProcessOperationList();

    private static final PrintOperationTaxes printOperationTaxes = new PrintOperationTaxes();

    public static void main(String[] args) {

        List<OperationDTO[]> operationsList =
                getOperationsToProcess.getOperationsList();

        List<List<TaxPaidDTO>> operationTaxesList =
                processOperationList.processOperationList(operationsList);

        printOperationTaxes.printOperationTaxes(operationTaxesList);

    }
}