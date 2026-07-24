package zotov;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MultiplicationTableTest {

    private final MultiplicationTable multiplicationTable = new MultiplicationTable();

    @Test
    void shouldGenerateTableForPositiveNumber() {

        String expected = "5 x 1 = 5" + System.lineSeparator() +
                "5 x 2 = 10" + System.lineSeparator() +
                "5 x 3 = 15" + System.lineSeparator() +
                "5 x 4 = 20" + System.lineSeparator() +
                "5 x 5 = 25" + System.lineSeparator() +
                "5 x 6 = 30" + System.lineSeparator() +
                "5 x 7 = 35" + System.lineSeparator() +
                "5 x 8 = 40" + System.lineSeparator() +
                "5 x 9 = 45" + System.lineSeparator() +
                "5 x 10 = 50";

        String result = multiplicationTable.generateTable(5);

        assertEquals(expected, result);
    }

    @Test
    void shouldGenerateTableForZero() {

        String expected = "0 x 1 = 0" + System.lineSeparator() +
                "0 x 2 = 0" + System.lineSeparator() +
                "0 x 3 = 0" + System.lineSeparator() +
                "0 x 4 = 0" + System.lineSeparator() +
                "0 x 5 = 0" + System.lineSeparator() +
                "0 x 6 = 0" + System.lineSeparator() +
                "0 x 7 = 0" + System.lineSeparator() +
                "0 x 8 = 0" + System.lineSeparator() +
                "0 x 9 = 0" + System.lineSeparator() +
                "0 x 10 = 0";

        assertEquals(expected, multiplicationTable.generateTable(0));
    }

    @Test
    void shouldGenerateTableForNegativeNumber() {

        String expected = "-2 x 1 = -2" + System.lineSeparator() +
                "-2 x 2 = -4" + System.lineSeparator() +
                "-2 x 3 = -6" + System.lineSeparator() +
                "-2 x 4 = -8" + System.lineSeparator() +
                "-2 x 5 = -10" + System.lineSeparator() +
                "-2 x 6 = -12" + System.lineSeparator() +
                "-2 x 7 = -14" + System.lineSeparator() +
                "-2 x 8 = -16" + System.lineSeparator() +
                "-2 x 9 = -18" + System.lineSeparator() +
                "-2 x 10 = -20";

        assertEquals(expected, multiplicationTable.generateTable(-2));
    }
}