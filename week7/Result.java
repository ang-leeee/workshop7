package week7;

public class Result
{
    double s1Marks;
    double s2Marks;
    double s3Marks;
    
    public Result(double s1Marks, double s2Marks, double s3Marks)
    {
        this.s1Marks =s1Marks;
        this.s2Marks = s2Marks;
        this.s3Marks= s3Marks;
    }
    
    void Total()
    {
        double total = s1Marks+s2Marks+s3Marks;
        double percentage= (total/300)*100;
        System.out.println("Total marks= "+total+ "\t Percentage= "+percentage+"%");
    }
}