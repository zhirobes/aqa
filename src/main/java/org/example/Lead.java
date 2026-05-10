package org.example;

public class Lead {
    String name;
    public  Lead(String name){
        this.name=name;
    }
    public void changeName(String name) {
        this.name = name;
    }
    public void printLeadInfo(){
        System.out.println("Имя: "+name);
    }

}
