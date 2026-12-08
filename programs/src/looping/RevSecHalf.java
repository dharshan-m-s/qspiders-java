package looping;

import java.util.Scanner;

public class RevSecHalf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number with even digits : ");
		int n=sc.nextInt();
		int digit=0;
		int temp=n;
		while(temp!=0)
		{
			digit++;
			temp/=10;
		}
		
		int div=1;
		for(int i=0;i<digit/2;i++)
			div*=10;
		int firsthalf=n/div;
		int secondhalf=n%div;
		int revsec=0;
		while(secondhalf!=0) {
			int rem=secondhalf%10;
			revsec=(revsec*10)+rem;
			secondhalf/=10;
		}
		int res=firsthalf*div+revsec;
		System.out.println("Reversed second part : "+res);
		sc.close();
		
		
	}

}
