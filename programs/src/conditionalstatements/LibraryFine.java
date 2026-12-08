package conditionalstatements;

import java.util.Scanner;

public class LibraryFine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no of days : ");
		int day=sc.nextInt();
		double fine =0;
		if(day<=5) {
			fine=day*0.50;
			System.out.println("fine : "+fine);}
		
		else if(day<=10) {
			fine=2.5+(day-5);
			System.out.println("fine : "+fine);}
		else if(day<=30) {
			fine=12.5+(day-10)*5;
			System.out.println("fine : "+fine);}
		else
			System.out.println("Membership is cancelled");
		sc.close();
	}

}
