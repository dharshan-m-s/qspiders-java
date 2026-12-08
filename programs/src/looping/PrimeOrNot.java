package looping;

import java.util.Scanner;

public class PrimeOrNot {
	public static boolean isPrime(int n)
	{
		if (n<=1)
			return false;
		for(int i=2;i<=Math.sqrt(n);i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int n=sc.nextInt();
		boolean res=isPrime(n);
		if(res)
			System.out.println(n+" is prime number");
		else 
			System.out.println(n+" is not a prime number");
		sc.close();
		
			
	

}
}
