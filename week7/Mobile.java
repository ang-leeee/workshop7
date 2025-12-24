package week7;

public class Mobile
{
   String brand;
   int price;
   
   public Mobile(String brand, int price)
   {
       this.brand=brand;
       this.price=price;
   }
   
   void isAffordable()
   {
       System.out.println("Affordable mobiles with price less than Rs.20000 are: ");
       System.out.println("Brand: "+brand+ "\t Price: Rs."+price);
   }
}