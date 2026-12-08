package array;

import java.util.Scanner;

public class SumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of the array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		int sum=0;
		for(int i=0;i<arr.length;i++) sum+=arr[i];
		System.out.println("Sum : "+sum);
		sc.close();

	}

}
