package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Брейк после вывода 5:\n");
        Cycles.runCycles();
        Cycles.getCollection();
        System.out.println("\nМониторинг крылышек:\n");
        for (int i = 0; i < 10; i++) {
            Cycles.getWingsLoadAlert();
        }
    }
}
