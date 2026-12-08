package conditionalstatements;

import java.util.Scanner;

public class PosNegOr0 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int a=sc.nextInt();
		if(a<0)
			System.out.println("Negative");
		else if(a>0)
			System.out.println("Positive");
		else
			System.out.println("Zero");
		sc.close();
	}

}
