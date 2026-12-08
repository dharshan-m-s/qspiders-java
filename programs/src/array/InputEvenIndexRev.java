package array;

import java.util.Scanner;

public class InputEvenIndexRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				Scanner sc=new Scanner(System.in);
				System.out.print("Enter array size : ");
				int[] arr=new int[sc.nextInt()];
				System.out.println("Enter array elements in reverse for even index");
				int lastindex=(arr.length/2==0)? arr.length-2 : arr.length-1;
				for(int i=lastindex;i>=0;i-=2) 
					arr[i]=sc.nextInt();
				System.out.println("Array with input only on even indexes");
				for(int i=0;i<arr.length;i++)
					System.out.print(arr[i]+" ");
				sc.close();
	}

}
