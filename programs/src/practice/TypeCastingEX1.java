package practice;

public class TypeCastingEX1 {
	public static void main(String[] args) {
		//int a=10.0; will produce error because there is a data loss so explicit typecasting cannot be done directly
		int a=(int)10.5;//since manually type casted this will work [narrowing]
		double d=10.0;//since no data loss explicit typecasting can be done directly
		System.out.println(a);
		System.out.println(d);
	}
}
