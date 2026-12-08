package encapsulation;


public class BankEx1 {
	public static void main(String[] args) {
		Bank acc=new Bank();
		acc.name="demo";
		acc.setAccno(1);
		acc.setInternetid(12345687);
		acc.setPassword("admin@123");
		System.out.println("Name : "+acc.name);
		System.out.println("Account Number : "+acc.getAccno());
		System.out.println("Internet Id : "+acc.getInternetid());
		System.out.println("Password : "+acc.getPassword());
		
	}
}
