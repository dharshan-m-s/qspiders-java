package looping;

import java.util.Scanner;

public class DigitsInNum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=sc.nextInt();
		int dig=0;
		while(n!=0)
		{
			dig++;
			n/=10;
		}
		System.out.println("Total no of digits is : "+dig);
		sc.close();
	}
}
