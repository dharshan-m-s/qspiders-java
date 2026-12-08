package conditionalstatements;

public class VarArgsEx1 {
	public static int add(int... a) {
		int res=0;
		for(int n: a)
			res+=n;
		return res;
	}
	public static int sub(int... a) {
		int res=a[0];
		for(int i=1;i<a.length-1;i++)
			res-=a[i];
		return res;
	}
	public static int mul(int... a) {
		int res=1;
		for(int n: a)
			res*=n;
		return res;
	}
	public static double div(int... a) {
		double res=a[0]*1.0;
		for(int i=1;i<a.length-1;i++)
			res/=a[i];
		return res;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(10,20,30,40,50));
		System.out.println(sub(10,20,30,40,50));
		System.out.println(mul(10,20,30,40,50));
		System.out.println(div(10,20,30,40,50));

	}

}
