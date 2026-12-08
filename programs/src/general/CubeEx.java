package general;
import java.util.Scanner;

public class CubeEx {
    public static int cube(int num)
    {
        return num*num*num;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int a=sc.nextInt();
        System.out.println("The cube of the number is : "+cube(a));
        sc.close();
    }
}
