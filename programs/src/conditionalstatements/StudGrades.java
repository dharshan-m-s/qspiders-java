package conditionalstatements;

import java.util.Scanner;

public class StudGrades {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter marks of physics : ");
		int phy=sc.nextInt();
		System.out.print("Enter marks of chemistry : ");
		int chem=sc.nextInt();
		System.out.print("Enter marks of biology : ");
		int bio=sc.nextInt();
		System.out.print("Enter marks of maths : ");
		int mat=sc.nextInt();
		System.out.print("Enter marks of computer : ");
		int com=sc.nextInt();
		int total=phy+chem+bio+mat+com;
		double percentage=(total/500.0)*100;
		if(percentage>=90)
			System.out.println("Percentage : "+percentage+" Grade A");
		else if(percentage>=80)
			System.out.println("Percentage : "+percentage+" Grade B");
		else if(percentage>=70)
			System.out.println("Percentage : "+percentage+" Grade C");
		else if(percentage>=60)
			System.out.println("Percentage : "+percentage+" Grade D");
		else if(percentage>=40)
			System.out.println("Percentage : "+percentage+" Grade E");
		else
			System.out.println("Percentage : "+percentage+" Grade F");
		sc.close();
		
	}
}
