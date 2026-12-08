package practice;
import java.util.Scanner;
public class Factorial {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(),res=1;
		for (int i=2;i<=n;i++)
			res*=i;
		System.out.println("Factorial of "+n+" is : "+res);
		sc.close();
	}
}
