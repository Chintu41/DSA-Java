import java.util.*;
class Task03{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter any number:");
        int n=sc.nextInt();
        if(n%2==0){
        System.out.println("is even");
        }
        else{
            System.out.println("is Odd");
        }
        sc.close();
    }
}