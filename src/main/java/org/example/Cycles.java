package org.example;

import java.util.ArrayList;
import java.util.Random;

public class Cycles {
    public static void runCycles() {
        int[] array = new int[7];
        for (int i = 0;i < 7; i++){
            array[i] = i+1;
        }
        for (int i = 0;i < 7; i++){
            System.out.println(array[i]);
            if (array[i] == 5){
                break;
            }
        }
    }
    public static void getCollection() {
        ArrayList<String> strings = new ArrayList<>();
        for (int i = 1;i < 11; i++){
            strings.add ("котэ " + i);
        }
        System.out.println("\nЭлементы коллекции:\n");
        for (String element : strings) {
            System.out.println(element);
        }
    }
    public static void getWingsLoadAlert(){
        int WingsLoad =(int) (Math.random() * 101);
        while (WingsLoad > 85){
            System.out.println("Крылышки в опасности! Нагрузка - "+ WingsLoad + "%");
            break;
        }

    }
}
