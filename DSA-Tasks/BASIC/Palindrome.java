import java.util.Scanner;
class Palindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter any number:");
        int num=sc.nextInt();
        int n=num;
        int reverse=0;
        while (num>0) { 
            int digit=num%10;
            reverse=reverse*10+digit;
            num=num/10;
        }
        System.out.println(reverse);
        if (reverse==n) {
            System.out.println("it is palindrome");
        }else{
            System.out.println("it is not palindrome");
        }
    }
}