import java.util.*;
class Task01{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter any Name:");
        String a=sc.nextLine();
        System.out.print("Enter age:");
        int b=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter city:");
        String c=sc.nextLine();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
                sc.close();
    }
    
}