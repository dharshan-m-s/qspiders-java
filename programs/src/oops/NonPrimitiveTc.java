package oops;
//upcasting example

class CarDemo{
	String name;
	CarDemo(String name){
		this.name=name;
	}
}

class Mini extends CarDemo{
	Mini(String name){
		super(name);
	}
	int price=5;
}

class Sedan extends CarDemo{
	Sedan(String name){
		super(name);
	}
	int price=6;
}

class Xl extends CarDemo{
	Xl(String name){
		super(name);
	}
	int price =10;
}

public class NonPrimitiveTc {
	public static void main(String[] args) {
		CarDemo c=new Mini("mini cooper");
		System.out.println(c.name);
		//System.out.println(c.price);
		//Downcasting
		if (c instanceof Sedan) {
		Sedan s=(Sedan)c;
		
		System.out.println(s.price);
	}}
}
