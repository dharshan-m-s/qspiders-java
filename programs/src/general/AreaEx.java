package general;
import java.util.Scanner;

public class AreaEx{
    public static void area(int r)
    {
        double area=(22.0/7)*r*r;
        System.out.println("Area : "+area);
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius of the circle : ");
        int rad=sc.nextInt();
        area(rad);
        sc.close();
    }
}