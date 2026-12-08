package array;

import java.util.Scanner;

public class SwapImmediateNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		for(int i=1;i<arr.length;i+=2) {
			int temp=arr[i-1];
			arr[i-1]=arr[i];
			arr[i]=temp;
		}
		System.out.println("Swapped immediate elements of the array");
		for(int i=0;i<arr.length;i++) System.out.print(arr[i]+" ");
		sc.close();
	}

}
