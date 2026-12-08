package array;

import java.util.Scanner;

public class ReverseArrayInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements in reverse");
		for(int i=arr.length-1;i>=0;i--) arr[i]=sc.nextInt();
		System.out.println("Reversed array ");
		for(int i=0;i<arr.length;i++) System.out.print(arr[i]+" ");
		sc.close();
	}

}
