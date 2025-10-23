public class Bitwise{
    public static void main(String[] args){
        int n=5;
        System.out.println("original binary (32bits):"+Integer.toBinaryString(n));
        int notN=~n;
        System.out.println("binary after bitwise not:"+Integer.toBinaryString(notN));
    }
}