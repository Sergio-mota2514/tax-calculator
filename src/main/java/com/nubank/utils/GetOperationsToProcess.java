package com.nubank.utils;

import com.google.gson.Gson;
import com.nubank.dto.OperationDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GetOperationsToProcess {

    private static final Gson gson = new Gson();

    public List<OperationDTO[]> getOperationsList() {

        // Resgatar os JSONs informados por Input Redirection
        Scanner scanner = new Scanner(System.in);
        StringBuilder allContent = new StringBuilder();
        while(scanner.hasNext()){
            allContent.append(scanner.next());
        }

        if(allContent.isEmpty()) {
            System.out.println("Refaça a execução realizando o input redirection.");
        }

        // Separar os JSON informados para Array
        String[] operationsString = allContent.toString().split("(?<=])");
        List<OperationDTO[]> operationsList = new ArrayList<>();

        //Converter cada JSON para objeto
        for (String operationString : operationsString) {
            OperationDTO[] operationDTOS = gson.fromJson(operationString, OperationDTO[].class);
            if (operationDTOS != null && operationDTOS.length > 0) {
                operationsList.add(operationDTOS);
            }
        }

        return operationsList;
    }

}
