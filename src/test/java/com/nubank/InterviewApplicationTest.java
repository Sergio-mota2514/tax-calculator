package com.nubank;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class InterviewApplicationTest {

    private InputStream originalSystemIn;

    @BeforeEach
    void setUp() {
        originalSystemIn = System.in; // Save original System.in
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalSystemIn); // Restore original System.in
    }

    @Test
    void case1Test() throws IOException {
        String fileName = "case1.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 1");
    }

    @Test
    void case2Test() throws IOException {
        String fileName = "case2.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 2");
    }

    @Test
    void case3Test() throws IOException {
        String fileName = "case3.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 3");
    }

    @Test
    void case4Test() throws IOException {
        String fileName = "case4.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 4");
    }

    @Test
    void case5Test() throws IOException {
        String fileName = "case5.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 5");
    }

    @Test
    void case6Test() throws IOException {
        String fileName = "case6.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 6");
    }

    @Test
    void case7Test() throws IOException {
        String fileName = "case7.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 7");
    }

    @Test
    void case8Test() throws IOException {
        String fileName = "case8.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 8");
    }

    @Test
    void case9Test() throws IOException {
        String fileName = "case9.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        Assertions.assertTrue(standardOutput.contains(expectedResult), "Assertion Case 9");
    }

    @Test
    void case1And2Test() throws IOException {
        String fileName = "case1_2.json";
        final ByteArrayOutputStream myOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(myOut));

        ByteArrayInputStream inputStream = getByteArrayInputStream("request",fileName);
        System.setIn(inputStream);

        String expectedResult =  new String(
                getByteArrayInputStream("response",fileName)
                        .readAllBytes(), StandardCharsets.UTF_8);

        Main.main(new String[]{});
        final String standardOutput = myOut.toString();
        for(String json: expectedResult.split("(?<=])")){
            json = json.replace("\r\n", "");
            Assertions.assertTrue(standardOutput.contains(json), "Assertion Case 1 and 2");
        }
    }

    private static ByteArrayInputStream getByteArrayInputStream(String folder, String jsonFile) throws IOException {

        ClassLoader classLoader = InterviewApplicationTest.class.getClassLoader();
        File file = new File(classLoader.getResource("json/" + folder + "/" + jsonFile).getFile());
        InputStream inputStream = new FileInputStream(file);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(inputStream.readAllBytes());
        return byteArrayInputStream;
    }
}
