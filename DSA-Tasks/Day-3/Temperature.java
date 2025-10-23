import java.util.Scanner;
public class Temperature{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a celsius:");
        int c=sc.nextInt();
        int f;
        f=(c*9/5)+32;
        System.out.println(f);
    }
}