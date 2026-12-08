package conditionalstatements;

import java.util.Scanner;

public class UpperOrLower {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a character : ");
		char ch=sc.next().charAt(0);
		if(ch>='A' && ch<='Z')
			System.out.println("Uppercase");
		else
			System.out.println("Lowercase");
		sc.close();
	}
}
