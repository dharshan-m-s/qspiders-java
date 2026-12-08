package oops;

public class ClassLoadingSequenceEx {
	static int a=10;
	int b=60;
	int c;
	{
		System.out.println("Inside not static initializer block");
	}
	static {
		System.out.println("Inside static initializer block");
	}
	ClassLoadingSequenceEx(int c){
		System.out.println("Inside constructor");
		this.c=c;
	}
	public static void main(String[] args) {
		System.out.println("Inside main program");
		System.out.println("Value of a : "+a);
		ClassLoadingSequenceEx e1=new ClassLoadingSequenceEx(50);
		System.out.println("Value of b : "+e1.b);
		System.out.println("Value of c : "+e1.c);
	}
}
