// explict typecasting
//import java.util.Scanner;                                         

public class Typecasting {

    public static void main(String[] args) {
//  System.out.println("enter any float number");
        //  float f=new Scanner(System.in).nextFloat();
        float f = 123.456f;
        System.out.println("enter any float number:");
        int n = (int) f;
        System.out.println("float f=" + f);
        System.out.println("Int n=" + n);
        byte i = (byte) f;
        System.out.println("byte=" + i);

    }
}
