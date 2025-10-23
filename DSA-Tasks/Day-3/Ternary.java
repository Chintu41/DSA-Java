
import java.util.Scanner;
public class Ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number:5");
        int a = sc.nextInt();
        if (a % 2 != 0) {
            System.out.print("the number is odd:" + a);
        }
        else{
            System.out.print("the number is even:"+a);
        }
    }
}
