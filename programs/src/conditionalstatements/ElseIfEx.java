package conditionalstatements;

import java.util.Scanner;

public class ElseIfEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers");
		int a=sc.nextInt(),b=sc.nextInt();
		if(a==b)
			System.out.println("Same");
		else if(a<b)
			System.out.println(a);
		else
			System.out.println(b);
		sc.close();

	}

}
