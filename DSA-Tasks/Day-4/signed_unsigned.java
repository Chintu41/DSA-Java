public class signed_unsigned{
    public static void main(String[] args){
        int n=-5;
        System.out.println("orignal bitwise:"+Integer.toBinaryString(n));
        int signed=n>>1;
        System.out.println("binary after n>>1:"+ Integer.toBinaryString(signed));
        int unsigned=n>>>1;
        System.out.println("binary after n>>>1:"+Integer.toBinaryString(unsigned));
    }
}