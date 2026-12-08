package general;
import java.util.Scanner;

public class EligibleToDonateBlood {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int age=sc.nextInt(),weight=sc.nextInt();
		if(age>21 && weight>=50) {
			System.out.println("Eligible to donate blood");
		}
		else {
			System.out.println("Not eligible to donate blood");
		}
		sc.close();
}
}
