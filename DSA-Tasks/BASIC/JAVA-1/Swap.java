import java.util.Scanner;
class Swap{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number:");
    int a=sc.nextInt();
    System.out.print("enter b value:");
    int b=sc.nextInt();
    int temp;
    temp=a;
    a=b;
    b=temp;
   System.out.print("before swap:"+a+" "+b);
   System.out.print("after swap:"+b+" "+a);  
}
}