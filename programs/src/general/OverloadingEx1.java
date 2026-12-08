package general;

public class OverloadingEx1 {
    
    public static void name(int n){
        System.out.println("Linux distros");
    }
    public static void name(char ch){
        System.out.println("Linux kernel");
    }
    public static void name(double db){
        System.out.println("Gnu");
    }

    public static void main(String[] args)
    {
        name(7);
        name('d');
        name(3.14);
    }
    
}
