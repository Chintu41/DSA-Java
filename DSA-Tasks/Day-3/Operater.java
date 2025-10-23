
import java.util.Scanner;

public class Operater {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int a = sc.nextInt();
        System.out.print("Enter b number:");
        int b = sc.nextInt();
        System.out.println("Addition:" + (a + b));
        System.out.println("Substraction:" + (a - b));
        System.out.println("Mulitiplication:" + (a * b));
        System.out.println("Division::" + (a / b));
        System.out.println("Modulas" + (a % b));

        System.out.println("greater than:" + (a > b));
        System.out.println("less than:" + (a < b));
        System.out.println("Equal to:" + (a == b));

        System.out.println("logical AND:" + (a > 5 && b < 10));
        System.out.println("Logical OR:" + (a > 10 || b < 10));
        System.out.println("logical not:" + (!(a > 10)));

        System.out.println("Bitwise and:" + (a & b));
        System.out.println("bitwise or:" + (a |b));
        System.out.println("left shift:" + (a << b));
        System.out.println("right shift:" + (a >> b));
    }
}
