package week7Tutorial;

public class Main
{
    public static void main(String[] args)
    {
        // class name s1= new classname();
        Student s1 = new Student();
        s1.name = "Sam";         // makin an object in class Student
        s1.collegeId = 10111;
        s1.age = 20; 
        
        System.out.println(s1.name);
        System.out.println(s1.collegeId);
        System.out.println(s1.age);
        s1.study();
        
        Student s2 = new Student();
        
        System.out.println();
        
        car c1= new car();
        c1.brand = "BMW";
        c1.colour="Black";
        c1.price= 10000000;
        
        c1.drive();
        
    }
}