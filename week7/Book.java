package week7;

public class Book
{
    //instance variables
    String title;
    String author;
    int price;
    
    //constructor
    public Book(String title, String author, int price) 
    {
        this.title = title; // this calls current object like b1,b2 and title attached tot his calls instance variable then another title calls constructor ko local variable
        this.author = author;
        this.price = price;
    }
}