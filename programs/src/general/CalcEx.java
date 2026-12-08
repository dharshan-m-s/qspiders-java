package general;
import java.util.Scanner;

public class CalcEx {
    
    public static int add(int a,int b)
    {
        return a+b;
    }
    public static int sub(int a,int b)
    {
        return a-b;
    }
    public static int mul(int a,int b)
    {
        return a*b;
    }
    public static double quotient(int a,int b)
    {
        return a/b;
    }
    public static int remainder(int a,int b)
    {
        return a%b;
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Addition : "+add(a,b));
        System.out.println("Subtraction : "+sub(a, b));
        System.out.println("Multiplication : "+mul(a, b));
        System.out.println("Quotient : "+quotient(a, b));
        System.out.println("Remainder : "+remainder(a, b));
        sc.close();
    }
}
