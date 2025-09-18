package com.nubank.utils;

import com.nubank.dto.OperationDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GetOperationsToProcessTest {

    private final InputStream systemIn = System.in;

    @AfterEach
    void tearDown() {
        // Restaura System.in para evitar efeitos colaterais
        System.setIn(systemIn);
    }

    @Test
    void testGetOperationsList_multipleLines() {
        String input = "[{\"operation\":\"buy\", \"unit-cost\":10.00, \"quantity\":10000}," +
                "{\"operation\":\"sell\", \"unit-cost\":20.00, \"quantity\":5000}]" +
                "[{\"operation\":\"buy\", \"unit-cost\":20.00, \"quantity\":10000}," +
                "{\"operation\":\"sell\", \"unit-cost\":10.00, \"quantity\":5000}]" +
                "\n"; // Linha vazia no final

        ByteArrayInputStream testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);

        GetOperationsToProcess processor = new GetOperationsToProcess();
        List<OperationDTO[]> result = processor.getOperationsList();

        assertEquals(2, result.size());

        OperationDTO[] first = result.get(0);
        assertEquals(2, first.length);
        assertEquals("buy", first[0].getOperation());
        assertEquals(new BigDecimal("10.00"), first[0].getUnitCost());
        assertEquals(10000, first[0].getQuantity());

        assertEquals("sell", first[1].getOperation());
        assertEquals(new BigDecimal("20.00"), first[1].getUnitCost());
        assertEquals(5000, first[1].getQuantity());

        OperationDTO[] second = result.get(1);
        assertEquals(2, second.length);
        assertEquals("buy", second[0].getOperation());
        assertEquals(new BigDecimal("20.00"), second[0].getUnitCost());
        assertEquals(10000, second[0].getQuantity());

        assertEquals("sell", second[1].getOperation());
        assertEquals(new BigDecimal("10.00"), second[1].getUnitCost());
        assertEquals(5000, second[1].getQuantity());
    }

    @Test
    void testGetOperationsList_emptyInput() {
        String input = "\n"; // Apenas linha vazia
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        GetOperationsToProcess processor = new GetOperationsToProcess();
        List<OperationDTO[]> result = processor.getOperationsList();

        // Deve retornar lista vazia
        assertTrue(result.isEmpty());
    }
}