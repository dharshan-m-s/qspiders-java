package array;

import java.util.Scanner;

public class InputEvenIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter array elements for even index");
		for(int i=0;i<arr.length;i+=2) arr[i]=sc.nextInt();
		System.out.println("Array with input only on even indexes");
		for(int i=0;i<arr.length;i++) System.out.print(arr[i]+" ");
		sc.close();
	}

}
