package array;

import java.util.Scanner;

public class Reverse2ndHalf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
		System.out.println("Second half reversed array");
		for(int i=0;i<arr.length/2;i++) System.out.print(arr[i]+" ");
		for(int i=arr.length-1;i>=arr.length/2;i--) System.out.print(arr[i]+" ");
		sc.close();
	}

}
