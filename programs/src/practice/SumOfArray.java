package practice;
import java.util.Scanner;

public class SumOfArray {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
    System.out.print("Enter size of array : ");
    int[] arr=new int[sc.nextInt()];
    int sum=0;
    System.out.println("Enter elements of array : ");
    for(int i=0;i<arr.length;i++) {
    	arr[i]=sc.nextInt();
    	sum+=arr[i];
    }
    System.out.println("Sum of the array : "+sum);
    sc.close();
    
}
}