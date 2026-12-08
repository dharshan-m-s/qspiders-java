package general;
import java.util.Scanner;
public class ConditionEx1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers :");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("Greatest among two number is ");
        System.out.print((a<b)? b : a);
        sc.close();
    }
    }
