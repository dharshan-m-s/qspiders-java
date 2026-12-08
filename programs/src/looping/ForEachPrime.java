package looping;

import java.util.Scanner;

public class ForEachPrime {
	public static boolean isPrime(int n) {
		if(n<2) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0)
				return false;
		}
		return true;		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no of elements : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter elements of the array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Prime numbers in the array : ");
		for(int n:arr) {
			if(isPrime(n))
				System.out.print(n+" ");
		}
		sc.close();
	}
}
