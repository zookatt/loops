package zotov;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        MultiplicationTable table = new MultiplicationTable();
        System.out.println(table.generateTable(5));
    }
}
