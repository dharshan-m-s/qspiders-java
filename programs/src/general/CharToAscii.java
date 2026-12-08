package general;
import java.util.Scanner;

public class CharToAscii{
    public static int charToInt(char a)
    {
        return (int)a;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a character : ");
        char ch=sc.next().charAt(0);
        System.out.println(ch+" -- in Ascii : "+charToInt(ch));
        sc.close();
    }
}