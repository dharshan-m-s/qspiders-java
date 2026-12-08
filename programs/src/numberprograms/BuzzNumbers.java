package numberprograms;

import java.util.Scanner;

public class BuzzNumbers {
	public static boolean buzz(int n) {
		if(n%7==0) {
			return true;
		}
		else if(n%10==7) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {

	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the number : ");
	int num=sc.nextInt();
	boolean res=buzz(num);
	if(res) {
		System.out.println("The number is Buzz number");
	}
	else {
		System.out.println("The number is not a Buzz number");
	}
}
}
