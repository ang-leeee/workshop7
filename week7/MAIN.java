package week7;

public class MAIN
{
    public static void main(String [] args)
    {
        //refering to constructor
        Book b1= new Book("Pride and Prejudice", "Jane Austin", 350);
        Book b2= new Book("The Alchemist","Paul Coelho",600);
        System.out.println("The details of Book 1 are as follows:");
        System.out.println("Title: "+b1.title+ "\tAuthor: "+b1.author+ "\tPrice: Rs."+b1.price);
        System.out.println("The details of Book 2 are as follows:");
        System.out.println("Title: "+b2.title+ "\tAuthor: "+b2.author+ "\tPrice: Rs." +b2.price);
        
        System.out.println();
        
        Rectangle R1 = new Rectangle();
        R1.length = 20;
        R1.breadth = 30;
        System.out.println("The length of rectangle is: "+R1.length);
        System.out.println("The breadth of rectangle is "+R1.breadth);
        R1.Rectangle();
        
        Rectangle R2 = new Rectangle();
        R2.length = 10.5;
        R2.breadth = 1.5;
        System.out.println("The length of rectangle is: "+R2.length);
        System.out.println("The breadth of rectangle is "+R2.breadth);
        R2.Rectangle();
        
        System.out.println();
        
        Employee e1 = new Employee();//default constructor/non-parametarized constructor = Employee()
        e1.id = 001;
        e1.name = "Angel";
        e1.salary = 2000000000;
        e1.details();
        
        Employee e2 = new Employee();
        e2.id = 002;
        e2.name = "Angur";
        e2.salary = 20;
        
        Employee e3 = new Employee();
        e3.id = 003;
        e3.name = "Bangur";
        e3.salary = 100;
        
        int emp[] ={e1.salary, e2.salary, e3.salary};
        int highest =emp[0];
        for(int i=0; i<emp.length;i++)
        {
            if(emp[i]>highest)
            {
                highest= emp[i];
            }
        }
        System.out.println("The highest salary among employees is: Rs."+highest);
        
        System.out.println();
        
        Laptop l1= new Laptop("ASUS", 16, 210000);
        Laptop l2= new Laptop("Acer", 32, 250000);
        Laptop l3= new Laptop("Hp", 8, 150000);
        Laptop[] storage={l1, l2, l3};
        for(int i=0;i<storage.length;i++)
        {
            if(storage[i].RAM>8)
            {
                storage[i].details();
            }
        }
        
        System.out.println();
        
        Mobile m1= new Mobile("Samsung", 200000);
        Mobile m2= new Mobile("Honor", 10000);
        Mobile m3= new Mobile("Apple", 100000);
        Mobile[] price={m1,m2,m3};
        for(int i =0; i<price.length; i++)
        {
            if(price[i].price<20000)
            {
                price[i].isAffordable();
            }
        }
        
        System.out.println();
        
        Result r1 = new Result(90, 87, 93);
        Result r2= new Result(95, 91, 97);
        r1.Total();
        r2.Total();
        
        // Scenario question of week 7
        BankAccount bA1=new BankAccount(123,"Angel Halwai",50000.0);
        BankAccount bA2=new BankAccount(405,"Diva Shrestha",6000);
        bA1.deposit(6000.0);
        bA1.withdraw(5000.0);
        bA1.currentBalance();
        
        bA2.deposit(3000);
        bA2.withdraw(300);
        bA2.currentBalance();
    }
}