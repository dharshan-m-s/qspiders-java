package oops;

public class EmployeeDetails {
 
	String name;
	int eid;
	EmployeeDetails(){
		
	}
	EmployeeDetails(int eid){
		this.eid=eid;
		System.out.println(this+" single parameter");
	}
	public static void main(String[] args) {
		EmployeeDetails e1=new EmployeeDetails();
		EmployeeDetails e2=new EmployeeDetails(2);
		System.out.println(e1.eid);
		System.out.println(e2.eid);
	}

}
