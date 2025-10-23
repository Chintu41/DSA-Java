import java.util.Scanner;
public class BMI{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter weight:");
        double kg = sc.nextDouble();
        System.out.print("Enter height:");
        double m = sc.nextDouble();
        double bmi = kg / (m * m);
        System.out.println("your bmi is " + String.format("%.2f", bmi));
    }
}