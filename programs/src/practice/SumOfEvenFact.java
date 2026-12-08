package practice;

import java.util.Scanner;

public class SumOfEvenFact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num=sc.nextInt();
		int sum=0;
		for(int i=2;i<=num;i+=2) {
			if(i%2==0)
				sum+=i;
		}
		System.out.println("Sum of even factors : "+sum);
		sc.close();
	}

}
