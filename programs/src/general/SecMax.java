package general;
import java.util.Scanner;

public class SecMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int res = ((a > b && a < c) || (a > c && a > b)) ? a : ((b > a && b < c) || (b > c && b < a)) ? b : c;
        System.out.println("Second greatest number is " + res);
        sc.close();
    }
}