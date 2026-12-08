package general;
import java.util.Scanner;

public class AvgMark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mark of Maths : ");
        int mat = sc.nextInt();
        System.out.print("Enter mark of English : ");
        int eng = sc.nextInt();
        System.out.print("Enter mark of Science : ");
        int sci = sc.nextInt();
        System.out.print("Enter mark of Computer : ");
        int com = sc.nextInt();
        System.out.print("Enter mark of Geography : ");
        int geo = sc.nextInt();
        int total = mat + eng + sci + com + geo;
        double avg = (double) total / 5;
        System.out.println("Total Marks : " + total);
        System.out.println("Average Marks : " + avg);
        sc.close();
    }
}