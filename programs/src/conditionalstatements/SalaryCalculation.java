package conditionalstatements;

import java.util.Scanner;

public class SalaryCalculation {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Basic Salary : ");
		int bsal=sc.nextInt();
		System.out.print("Enter current year : ");
		int cyr=sc.nextInt();
		System.out.print("Enter Joining year : ");
		int jyr=sc.nextInt();
		double salary=0;
		if(bsal<=10000)
			salary=bsal+(bsal*0.20)+(bsal*0.80);
		else if(bsal<=20000)
			salary=bsal+(bsal*0.25)+(bsal*0.90);
		else
			salary=bsal+(bsal*0.30)+(bsal*0.95);
		if(cyr-jyr > 3)
			salary += 2500;
		System.out.println("Total salary : "+salary);
		sc.close();
		
	}
}
