package looping;

import java.util.Scanner;

public class FibonacciNxtNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter end value : ");
		int n=sc.nextInt();
		int a=0,b=1,c=1;
		System.out.println("Fibanocci Series");
		System.out.print(a+" ");
		for(int i=1;i<n;i++)
		{
			System.out.print(c+1+" ");
			c=a+b;
			a=b;
			b=c;
		}
		sc.close();

	}

}
