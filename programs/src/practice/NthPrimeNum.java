package practice;

import java.util.Scanner;

public class NthPrimeNum {
	
	public static int nthPrime(int n) {
		int count=0,start=2;
		while(true) {
			boolean res=true;
			for(int i=2;i<=start/2;i++) {
				if(start%i==0) {
					res=false;
					break;
				}
			}
			if(res) {
				count++;
				if(count==n) {
					return start;
				}
			}
			start++;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a=sc.nextInt();
		System.out.println("nth prime number : "+nthPrime(a));
		sc.close();

	}

}
