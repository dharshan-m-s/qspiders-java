package general;
import java.util.Scanner;

public class ConditionEx3{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter units : ");
		int unit=sc.nextInt();
		double res=(unit<=100)? unit*1.5 : 150+(unit-100)*2;
		System.out.println("The electricity bill is : "+res);
		sc.close();
	}
}