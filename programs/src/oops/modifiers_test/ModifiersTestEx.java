package oops.modifiers_test;
import oops.modifiers.*;
public class ModifiersTestEx {
	public static void main(String[] args) {
		ModifiersEx ref=new ModifiersEx();
		//public members can be used in different package by importing the required class
		System.out.println(ref.b);
		System.out.println(ModifiersEx.a);
		}
}