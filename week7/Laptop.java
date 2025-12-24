package week7;

public class Laptop
{
    String brand;
    int RAM;
    int price;
    
    public Laptop(String brand, int RAM, int price)
    {
        this.brand= brand;
        this.RAM = RAM;
        this.price = price;
    }
    
    void details() //making an method
    {
        System.out.println("The details of laptop having storage greater than 8 GB are: ");
        System.out.println("Brand: "+brand+ "\t RAM= "+RAM+ "\t Price: Rs."+price);
    }
}