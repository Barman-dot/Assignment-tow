/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */

public class Book {
    String title;
    String author;
    double price;

    public Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        price = 0.0;
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book("1984", "George Orwell");
        Book book3 = new Book("Java Basics", "Kaushik Barman", 350);

        System.out.println("Book1: " + book1.title + ", " + book1.author + ", " + book1.price);
        System.out.println("Book2: " + book2.title + ", " + book2.author + ", " + book2.price);
        System.out.println("Book3: " + book3.title + ", " + book3.author + ", " + book3.price);
    }
}
