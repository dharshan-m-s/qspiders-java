package practice;

import java.util.Scanner;

public class TwinPrime {
	 public static boolean isPrime(int n){
	        if(n<2)
	        return false;
	        for(int i=2;i<=n/2;i++){
	            if(n%i==0)
	            return false;
	        }
	        return true;
	    }
	 public static String twinPrime(int a,int b) {
		 if(isPrime(a) && isPrime(b) && Math.abs(a-b)==2)
			 return "Twin Primes";
		 return "Not twin primes";
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num1=sc.nextInt();
		System.out.print("Enter the number : ");
		int num2=sc.nextInt();
		System.out.println("The number is  "+twinPrime(num1,num2));
		sc.close();

	}

}
