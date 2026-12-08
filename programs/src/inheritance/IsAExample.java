package inheritance;

class Parent{
	static String name = "parent";
	int a=10;
}

public class IsAExample extends Parent{
	static String name="child";
	int b=20;
	
	public static void main(String[] args) {
		IsAExample e=new IsAExample();
		System.out.println(e.b);
		System.out.println(e.a);
	}
}
