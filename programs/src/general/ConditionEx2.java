package general;
import java.util.Scanner;
public class ConditionEx2{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int max = (a<b) ? ((b<c) ? c : b): ((a<c) ? c : a);
        System.out.println("Maximum number is : "+max);
        sc.close();
    }
}