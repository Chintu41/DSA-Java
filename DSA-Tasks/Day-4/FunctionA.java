//Function with Parameters & Return Type
public class FunctionA {
    public static int max(int a,int b) {
        if(a>b)
        return a;
        else
        return b;
    }
    public static void main(String[] args) {
        int a=10, b=25;
        System.out.println("greater number:"+max(a,b));
    }
}
