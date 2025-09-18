package com.nubank.service;

import com.nubank.dto.OperationDTO;
import com.nubank.dto.TaxPaidDTO;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProcessOperationListTest {

    private final ProcessOperationList processor = new ProcessOperationList();

    @Test
    void testProcessOperationList_multipleOperationArrays() {
        OperationDTO[] operations1 = {
                new OperationDTO("buy", new BigDecimal("10.00"), 1000),
                new OperationDTO("buy", new BigDecimal("15.00"), 1000)
        };

        OperationDTO[] operations2 = {
                new OperationDTO("buy", new BigDecimal("20.00"), 2000),
                new OperationDTO("sell", new BigDecimal("10.00"), 1000)
        };

        List<OperationDTO[]> operationsList = Arrays.asList(operations1, operations2);

        List<List<TaxPaidDTO>> taxesList = processor.processOperationList(operationsList);

        // duas listas de impostos (uma para cada array)
        assertEquals(2, taxesList.size());

        // Testa tamanho das listas internas (de impostos)
        assertEquals(2, taxesList.get(0).size());
        assertEquals(2, taxesList.get(1).size());
    }
}
