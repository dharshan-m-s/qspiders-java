package conditionalstatements;

import java.util.Scanner;

public class SwitchCaseEx {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a character : ");
		char ch=sc.next().charAt(0);
		switch(ch)
		{
		case 'm' | 'M':
			System.out.println("Monday");
			break;
		case 't' | 'T':
			System.out.println("Tuesday");
			break;
		case 'w' | 'W':
			System.out.println("Wednesday");
			break;
		case 'h' | 'H':
			System.out.println("Thursday");
			break;
		case 'f' | 'F':
			System.out.println("Friday");
			break;
		case 's' | 'S':
			System.out.println("Saturday");
			break;
		case 'a' | 'A':
			System.out.println("Sunday");
			break;
		default:
			System.out.println("Invalid choice");
		}
		sc.close();
	}
}
