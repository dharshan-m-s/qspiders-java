package practice;

import java.util.Scanner;

public class IsIncreasingNumber {
	public static boolean isIncreasing(int n) {
		int lastdig=n%10;
		n/=10;
	    while(lastdig!=0) {
	    	int dig=n%10;
	    	if(lastdig<dig)
	    		return false;
	    	lastdig=dig;
	    	n/=10;
	    }
	    return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int num=sc.nextInt();
		if(isIncreasing(num))
			System.out.println("The number is increasing");
		else
			System.out.println("The number is not increasing");
		sc.close();
	}

}
