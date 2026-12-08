package abstraction;

import java.util.Scanner;

public class CalcDashboard {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Add a=new Add();
		Subtraction s=new Subtraction();
		Multiplication m=new Multiplication();
		Division d=new Division();
		System.out.println("Enter two numbers : ");
		int num1=sc.nextInt(),num2=sc.nextInt();
		a.calculate(num1, num2);
		s.calculate(num1, num2);
		m.calculate(num1, num2);
		d.calculate(num1, num2);
		sc.close();
	}
}