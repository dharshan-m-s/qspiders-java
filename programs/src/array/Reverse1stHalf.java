package array;

import java.util.Scanner;

public class Reverse1stHalf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		System.out.println("First half reversed array");
		for(int i=arr.length/2-1;i>=0;i--) System.out.print(arr[i]+" ");
		for(int i=arr.length/2;i<arr.length;i++) System.out.print(arr[i]+" ");
		sc.close();
	}

}
