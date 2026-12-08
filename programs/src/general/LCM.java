package general;
import java.util.Scanner;
public class LCM {
	public static int lcm(int a,int b) {
		int large=(a<b)?b:a;
		for(int i=large;;i+=large) {
			if(i%a==0 && i%b==0) {
				return i;
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value for a and b");
		int a=sc.nextInt(),b=sc.nextInt();
		System.out.print(lcm(a,b));
		sc.close();
	}
}
