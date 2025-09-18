package com.nubank.utils;

import com.nubank.dto.TaxPaidDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PrintOperationTaxesTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testPrintOperationTaxes_singleList() {
        PrintOperationTaxes printer = new PrintOperationTaxes();

        TaxPaidDTO tax1 = new TaxPaidDTO(new BigDecimal("0.0"));
        TaxPaidDTO tax2 = new TaxPaidDTO(new BigDecimal("10000.0"));

        List<TaxPaidDTO> taxes = Arrays.asList(tax1, tax2);
        List<List<TaxPaidDTO>> operationTaxesList = List.of(taxes);

        printer.printOperationTaxes(operationTaxesList);

        String output = outContent.toString().trim();
        // Deve imprimir a lista de TaxPaidDTO.toString()
        assertTrue(output.contains("0.0"));
        assertTrue(output.contains("10000.0"));
        assertTrue(output.startsWith("[") && output.endsWith("]"));
    }

    @Test
    void testPrintOperationTaxes_multipleLists() {
        PrintOperationTaxes printer = new PrintOperationTaxes();

        List<TaxPaidDTO> list1 = List.of(new TaxPaidDTO(new BigDecimal("0.0")));
        List<TaxPaidDTO> list2 = List.of(new TaxPaidDTO(new BigDecimal("1500.5")));
        List<List<TaxPaidDTO>> operationTaxesList = Arrays.asList(list1, list2);

        printer.printOperationTaxes(operationTaxesList);

        String output = outContent.toString().trim();

        // Deve conter ambas as listas impressas em linhas separadas
        String[] lines = output.split(System.lineSeparator());
        assertEquals(2, lines.length);
        assertTrue(lines[0].contains("0.0"));
        assertTrue(lines[1].contains("1500.5"));
    }
}
