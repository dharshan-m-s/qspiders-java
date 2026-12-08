package array;

import java.util.Arrays;
import java.util.Scanner;


public class MidEleForEach {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no of elements : ");
		int[] arr=new int[sc.nextInt()];
		System.out.println("Enter elements of the array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		System.out.println("The sorted array is : "+Arrays.toString(arr));
		
		System.out.print("The middle element of sorted array is : ");
		int i=0;
		for(int n:arr) {
			if(i==arr.length/2) {
				System.out.println(n);
				break;
			}
			i++;
			
		}

		sc.close();
	}

}
