package conditionalstatements;

import java.util.Scanner;

public class ElectricityBill {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the units : ");
		int unit=sc.nextInt();
		double bill=0; 
		if(unit<=50)
			bill=unit*0.5;
		else if(unit<=150)
			bill=25+(unit-50)*0.75;
		else if(unit<=250)
			bill=100+(unit-150)*1.20;
		else {
			double bi=220+(unit-250)*1.50;
			bill=bi+(bi*0.20);
		}
		System.out.println("Electricity bill : "+bill);
		sc.close();
	}
}
