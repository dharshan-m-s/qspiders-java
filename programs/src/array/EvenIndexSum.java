package array;

import java.util.Scanner;

public class EvenIndexSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		int evensum=0;
		for(int i=0;i<arr.length;i+=2) evensum+=arr[i];
		System.out.println("Sum of all elements in even index : "+evensum);
		sc.close();
	}

}
