package general;
import java.util.Scanner;

public class Rect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of rectangle : ");
        float len = sc.nextInt();
        System.out.print("Enter breadth of rectangle : ");
        float bre = sc.nextInt();
        float peri = 2 * (len + bre);
        float area = len * bre;
        System.out.println("Perimeter : " + peri);
        System.out.println("Area " + area);
        sc.close();
    }
}