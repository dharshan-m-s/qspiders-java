package oops;

class Pen{
	String name;
	String brand;
	String color;
}

public class PenDetails {
	public static void main(String[] args) {
		Pen p1=new Pen();
		Pen p2=new Pen();
		Pen p3=new Pen();
		p1.name="magicpen";
		p1.brand="cello";
		p1.color="white";
		p2.name="XO";
		p2.brand="Hauser";
		p2.color="blue";
		p3.name="v7";
		p3.brand="rorito";
		p3.color="black";
		System.out.println(p1.name);
		System.out.println(p1.brand);
		System.out.println(p1.color);
		System.out.println(p2.name);
		System.out.println(p2.brand);
		System.out.println(p2.color);
		System.out.println(p3.name);
		System.out.println(p3.brand);
		System.out.println(p3.color);
		
	}
}
