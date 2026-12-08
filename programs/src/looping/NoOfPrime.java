package looping;

import java.util.Scanner;

public class NoOfPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Starting value : ");
		int st=sc.nextInt();
		System.out.print("No of prime numbers : ");
		int n=sc.nextInt();
		int count=0;
		while(count<n)
		{
			boolean res=false;
			for(int i=2;i<=st/2;i++)
			{
				
				if(st%i ==0)
				{
					res=true;
					break;
				}
				
			}
			if(res==false) {
				System.out.println(st);
				count++;}
			st++;
			
		}
		sc.close();
	}

}
