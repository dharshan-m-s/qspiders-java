package oops;
class Payment{
	public void pay() {
		System.out.println("payment is done");
	}
}
class Upi extends Payment{
	public void pay() {
		System.out.println("Payment done using UPI");
	}
}
class CreditCard extends Payment{
	public void pay() {
		System.out.println("Payment done using credit card");
	}
}
public class OveridingEx {
public static void main(String[] args) {
	Payment p;
	p=new CreditCard();
	p.pay();
}
}
