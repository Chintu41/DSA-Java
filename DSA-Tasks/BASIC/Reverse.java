import java.util.Scanner;
class Reverse{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter any number");
     int num=sc.nextInt();
    int Reverse=0;
        while(num>0) { 
        int digit=num%10;
        Reverse=Reverse*10+digit;
        num=num/10;
        }
        System.out.println(Reverse);
    }
}