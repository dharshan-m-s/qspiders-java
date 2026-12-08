package array;

import java.util.Scanner;

public class AverageOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		int sum=0;
		double avg;
		for(int i=0;i<arr.length;i++) sum+=arr[i];
		avg=(double)sum/arr.length;
		System.out.println("Average of array : "+avg);
		sc.close();
		
	}

}
