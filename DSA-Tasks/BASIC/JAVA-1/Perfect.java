import java.util.Scanner;

public class Perfect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Divisors of " + n + " are:");
        for (int i = 1; i <= n; i++) {   // OR use i <= n/2 for proper divisors
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
