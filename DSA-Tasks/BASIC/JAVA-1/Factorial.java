import java.util.Scanner;
public class Factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter any number");
    int a=sc.nextInt();
    int count=1;
    for(int i=a;i>=1;i--){
        count=count*i;
    } 
    System.out.println(count);
    }
}