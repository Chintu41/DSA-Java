
import java.util.Scanner;

class Trailbyzero {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any factorial number:");
        int num = sc.nextInt();
        int count=0;
        while (num < 0) {
            int n = num / 5;
            count=count+n;
        }
        System.out.println(count);
    }
}
