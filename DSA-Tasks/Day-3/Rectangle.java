
import java.util.Scanner;

public class Rectangle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter length:");
        int length = sc.nextInt();

        System.out.print("enter breadth:");
        int breadth = sc.nextInt();

         int area = length * breadth;
         int parameter = 2 * (length + breadth);
         
        System.out.println(area);
        System.out.println(parameter);
    }
}
