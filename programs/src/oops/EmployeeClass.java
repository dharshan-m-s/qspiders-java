package oops;
import java.util.Scanner;
class Employee{
	int eid;
	String ename;
	double salary;
	
	void work() {
		System.out.println("Attend meeting");
	}
}

public class EmployeeClass {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Employee emp1 = new Employee();
		System.out.print("Emp id : ");
		emp1.eid=sc.nextInt();
		System.out.print("Emp name : ");
		emp1.ename=sc.next();
		System.out.print("Salary : ");
		emp1.salary=sc.nextDouble();
		System.out.println("Emp id : "+emp1.eid);
		System.out.println("Emp name : "+emp1.ename);
		System.out.println("Salary : "+emp1.salary);
		emp1.work();
		sc.close();
	}
}
