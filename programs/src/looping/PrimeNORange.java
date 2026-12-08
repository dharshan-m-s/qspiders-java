package looping;

import java.util.Scanner;

public class PrimeNORange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter start value : ");
		int st=sc.nextInt();
		System.out.print("Enter end value : ");
		int end=sc.nextInt();
		for(;st<=end;st++) {
			boolean res=false;
			if(st<2)
				System.out.println(st+"is a non prime number");
			
			for(int j=2;j<=st/2;j++) {
				if(st%j==0)
				{
					System.out.println(st+" is a non prime number");
					res=true;
					break;
				}
			}
			if(res==false)
				System.out.println(st+" is a prime number");
		}
		sc.close();
	}

}
