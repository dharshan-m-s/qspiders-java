package array;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr1=new int[sc.nextInt()];
		int[] arr2=new int[arr1.length];
		System.out.println("Enter array elements");
		for(int i=0;i<arr1.length;i++) 
			arr1[i]=sc.nextInt();
		for(int i=0, j=arr2.length-1 ; i<arr1.length && j>=0 ; i++ , j--)
			arr2[i]=arr1[j];
		System.out.println("Reversed array ");
		for(int i=0;i<arr2.length;i++) 
			System.out.print(arr2[i]+" ");
		sc.close();
		
		
	}

}
