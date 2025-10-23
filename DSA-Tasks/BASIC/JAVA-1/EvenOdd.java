import java.util.Scanner;
public class EvenOdd{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter any number:");
        int a=sc.nextInt();
        sc.nextLine();
        if(a%2==0){
            System.out.println("Odd:"+a);
        }
        else{
            System.out.println("even:"+a);
        }
    }
}