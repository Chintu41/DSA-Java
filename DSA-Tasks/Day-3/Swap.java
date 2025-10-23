import java.util.Scanner;
public class Swap{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a value");
        int a=sc.nextInt();
        System.out.print("enter b value");
        int b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("before swaping:"+a+" "+b);
        System.out.println("After swapping"+a+" "+b);
    }
}