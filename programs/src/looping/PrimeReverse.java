package looping;

import java.util.Scanner;

public class PrimeReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the upper value (top value) : ");
		int top=sc.nextInt();
		System.out.print("Enter the lower value (low value) : ");
		int btm=sc.nextInt();
		for(int i=top;i>=btm;i--)
		{
			if(i==0 || i==1)
				continue;
			boolean res=false;
			for(int j=2;j<=i/2;j++) {
				if(i%j==0)
				{
					res=true;
					break;
				}
			}
			if(res==false)
				System.out.println(i);
		}
		sc.close();
	}
	

}
