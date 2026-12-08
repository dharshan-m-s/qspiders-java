package oops.modifiers;

public class ModifiersEx {
	public static int a=10;
	public int b=40;
	private int c=50;
	protected int d=30;
	public static void main(String[] args) {
		System.out.println(ModifiersEx.a);
		System.out.println(new ModifiersEx().b);
		ModifiersEx ref=new ModifiersEx();
		System.out.println(ref.c);
	}
}
