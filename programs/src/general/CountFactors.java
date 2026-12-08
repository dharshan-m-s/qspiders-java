package general;
import java.util.Scanner;
public class CountFactors {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt(),count=1;
		for(int i=1;i<=n/2;i++) {
			if (n%i==0)
				count++;
		}
		System.out.println("Count of factors : "+count);
		if(count==2) {
			System.out.println("Prime number");
		}
		else {
			System.out.println("Non prime number");
		}
		sc.close();
	}
}
