package looping;

import java.util.Scanner;

public class EvenNumRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter start value : ");
		int beg=sc.nextInt();
		System.out.print("Enter end value : ");
		int end=sc.nextInt();
		System.out.println("Even number range");
		for(;beg<=end;beg++)
		{
			if(beg%2==0)
				System.out.println(beg);
		}
		sc.close();
	}

}
