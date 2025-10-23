
import java.util.Scanner;

public class Prepost {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int a =sc.nextInt();
        System.out.println("Pre-increment:"+(++a));
        System.out.println("Post-increment:"+ (a++) +" "+a);
        System.out.println("Pre-decrement:"+(--a));
        System.out.println("Post-decrement:"+(a--) +" "+a);

    }
}
