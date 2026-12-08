package oops;
class Car1{
	String brand;
	int cc;
	String color;
	double price;
}
public class CarDetails {
	public static void main(String[] args) {
		Car1 c1=new Car1();
		Car1 c2=new Car1();
		c1.brand="Hyundai";;
		c1.cc=1200;
		c1.color="Red";
		c1.price=600000;
		c2.brand="Mahindra";
		c2.cc=1600;
		c2.color="Blue";
		c2.price=1500000;
		System.out.println(c1.brand);
		System.out.println(c1.cc);
		System.out.println(c1.color);
		System.out.println(c1.price);
		System.out.println(c2.brand);
		System.out.println(c2.cc);
		System.out.println(c2.color);
		System.out.println(c2.price);
	}

}
