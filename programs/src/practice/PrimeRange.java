package practice;

import java.util.Scanner;

public class PrimeRange {
	
	public static int primeRange(int a,int b) {
		int sum=0;
		for(;a<=b;a++) {
			if(a<2)
				continue;
			boolean res=true;
			for(int i=2;i<=a/2;i++) {
				if(a%i==0)
				{
					res=false;
					break;
				}
				
			}
			if(res)
				sum+=a;
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter starting element : ");
		int a=sc.nextInt();
		System.out.print("Enter ending element : ");
		int b=sc.nextInt();
		int res=primeRange(a,b);
		System.out.println("Sum of prime numbers in the range : "+res);
		sc.close();
	}

}
