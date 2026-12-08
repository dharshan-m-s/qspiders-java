package oops.modifiers;

public class Ex {
	public static void main(String[] args) {
		ModifiersEx obj=new ModifiersEx();
		//public variable can be used in different class same package 
		System.out.println(ModifiersEx.a);
		System.out.println(obj.b);
	}
}
