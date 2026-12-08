package practice;

import java.util.Scanner;

public class Emrip {
	public static boolean isPrime(int n) {
		if(n<2)
			return false;
		for(int i=2;i<n/2;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
	public static int rev(int n) {
		int temp=n,rev=0;
		while(temp!=0) {
			rev=(rev*10)+(temp%10);
			temp/=10;
		}
		return rev;
		
	}
	public static String emrip(int n) {
		boolean prime=isPrime(n);
		boolean revprime=isPrime(rev(n));
		boolean pali=(n == rev(n));
		if(prime && revprime && !pali)
			return "Emrip";
		return "Not Emrip";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num=sc.nextInt();
		System.out.println("The number is "+emrip(num));
		sc.close();

	}

}
