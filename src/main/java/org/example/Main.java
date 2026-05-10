package org.example;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        System.out.println("задания с бибиками:\n");
        Car car1 = new Car("лада","калина",988);
        Car car2 = new Car("BMW","X5",2010);
        Car car3 = new Car("Horch","901",1936);
        car1.printCarInfo();
        car2.printCarInfo();
        car3.printCarInfo();
        System.out.println("\nзадания с лидом:\n");
        Lead lead1 = new Lead("Анатолий");
        lead1.printLeadInfo();
        System.out.println("Имя до изменения:");
        lead1.changeName("Евгений");
        System.out.println("Имя после изменения:");
        lead1.printLeadInfo();
        System.out.println("\nзадания с массивом:\n");
        Student student1 = new Student("Васил", 15 , new int[] {5,5,4,2,5} );
        Student student2 = new Student("Петруша", 16 , new int[] {2,3,4,2,5} );
        Student student3 = new Student("Ираннн", 15 , new int[] {5,5,4,4,5} );
        float avg = UtilityCalc.getAvgGrades(student1.grades);
        System.out.println("Средний балл ученика " + student1.name + ": " + avg);
        avg = UtilityCalc.getAvgGrades(student2.grades);
        System.out.println("Средний балл ученика " + student2.name + ": " + avg);
        avg = UtilityCalc.getAvgGrades(student3.grades);
        System.out.println("Средний балл ученика " + student3.name + ": " + avg);
        String [] allStudentName = {student1.name,student2.name,student3.name};
        System.out.println("\n Имена студентов,у которых имя больше 5 букв:\n");
        allStudentName = UtilityCalc.get5MoreLetter(allStudentName);
        System.out.println(Arrays.toString(allStudentName));
        ArrayList<Student> Students = new ArrayList<>();
        Students.add(new Student("Кеша", 15 , new int[] {5,5,4,2,5}));
        Students.add(new Student("Лера", 16 , new int[] {5,5,5,5,5}));
        Students.add(new Student("Фреди", 15 , new int[] {2,2,2,2,5}));
        Students.add(new Student("Вика", 15 , new int[] {4,4,4,4,4,4,4,4,4,5}));
        for (Student student : Students) {
            System.out.println("Средний балл ученика " + student.name + ":" + UtilityCalc.getAvgGrades(student.grades));
        }
        System.out.println("\nИмена учеников со средним баллом выше 4.1:");
        for (Student student : Students) {
            if (UtilityCalc.getAvgGrades(student.grades) > 4.1){
                System.out.println(student.name);
            }
        }
        System.out.println("\nМетод день недели:\n");
        UtilityCalc.getDotW(1);
        UtilityCalc.getDotW(3);
        UtilityCalc.getDotW(7);
        ArrayList<Integer> randomNumbers = new ArrayList<>();
        System.out.println("\nСписок рандмоных чисел:");
        for (int i = 0; i < 9; i++){
            randomNumbers.add((int) (Math.random() * 1000));
            System.out.println(randomNumbers.get(i));
        }
        int max = 0;
        for (Integer randomNumber : randomNumbers){
            if ( max < randomNumber){
                max = randomNumber;
            }
        }

        System.out.println("\nМакс число:" + max);
    }
}