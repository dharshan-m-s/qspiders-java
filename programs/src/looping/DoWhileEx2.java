package looping;

import java.util.Scanner;

public class DoWhileEx2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter start value : ");
		int beg=sc.nextInt();
		System.out.print("Enter end value : ");
		int end=sc.nextInt();
		do {
			System.out.println(beg);
			beg++;
		}while(beg<=end);
		sc.close();
	}
}
