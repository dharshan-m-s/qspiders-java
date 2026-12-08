package array;

import java.util.Arrays;
import java.util.Scanner;

public class SortReverseArray {
	public static void reverse(int[] a) {
		int i=0,j=a.length-1;
		while(i<j) {
			int temp=a[i];
			a[i++]=a[j];
			a[j--]=temp;
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter elements of array");
		for(int i=0;i<arr.length;i++)
			arr[i]=sc.nextInt();
		Arrays.sort(arr);
		reverse(arr);
		System.out.println("Array after sorting and reversing");
		for(int n:arr)
			System.out.print(n+" ");
		sc.close();
	}

}
