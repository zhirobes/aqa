package org.example;

public class Car {///Создай класс Car с полями brand, model, year
    String brand;
    String model;
    int year;
    public Car(String brand,String model,int year){ ///Добавь конструктор и метод printCarInfo(), который выводит всю информацию о машине
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    public void printCarInfo(){
        System.out.println("инфа о бибике: \n марка: "+brand);
        System.out.println(" модель: "+model);
        System.out.println(" год: "+year);
    }

}

