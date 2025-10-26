/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */
public class Cat {
    String name;
    int age;

    public Cat() {
        name = "Unknown";
        age = 0;
    }

    public static void main(String[] args) {
        Cat myCat = new Cat();
        System.out.println("Cat Name: " + myCat.name);
        System.out.println("Cat Age: " + myCat.age);
    }
}

