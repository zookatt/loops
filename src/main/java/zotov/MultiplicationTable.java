package zotov;

public class MultiplicationTable {
    public String generateTable(int number) {
        StringBuilder table = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            table.append(generateLine(number, i));
            if (i < 10) {
                table.append(System.lineSeparator());
            }
        }
        return table.toString();
    }

    private String generateLine(int number, int multiplier) {
        return number + " x " + multiplier + " = " + (number * multiplier);
    }
}