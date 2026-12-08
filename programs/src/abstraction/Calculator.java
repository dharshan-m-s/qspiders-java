package abstraction;

public abstract class Calculator {
	public abstract void calculate(int a,int b);
}
class Add extends Calculator{
	public void calculate(int a,int b) {
		System.out.println("Addition of "+a+" and  "+b+" is "+(a+b));
	}
}
class Subtraction extends Calculator{
	public void calculate(int a,int b) {
		System.out.println("Subtraction of "+a+" and  "+b+" is "+(a-b));
	}
}
class Multiplication extends Calculator{
	public void calculate(int a,int b) {
		System.out.println("Multiplication of "+a+" and  "+b+" is "+(a*b));
	}
}
class Division extends Calculator{
	public void calculate(int a,int b) {
		System.out.println("Division of "+a+" and  "+b+" is "+ (a/b));
	}
}