package looping;

import java.util.Scanner;

public class WhileEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter start value : ");
		int beg=sc.nextInt();
		System.out.print("Enter end value : ");
		int end=sc.nextInt();
		while(beg<=end)
		{
			System.out.println(beg);
			beg++;
		}
		sc.close();
	}
	

}
