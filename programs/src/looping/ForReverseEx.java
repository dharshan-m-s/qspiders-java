package looping;

import java.util.Scanner;

public class ForReverseEx {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the end range : ");
		int n=sc.nextInt();
		for(int i=n;i>0;i--)
			System.out.println(i);
		sc.close();
	}
}
