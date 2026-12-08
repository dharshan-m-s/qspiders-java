package general;

public class OverloadingEx2 {
    public static int area(int l){
        return l*l;
    }
    public static double area(double r){
        return (22.0/7)*r*r;
    }
    public static int area(int l,int b){
        return l*b;
    }

    public static void main(String[] args){
        System.out.println(area(7));
        System.out.println(area(7.7));
        System.out.println(area(5,7));
    }
}
