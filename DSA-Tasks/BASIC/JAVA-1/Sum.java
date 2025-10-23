import java.util.Scanner;
class Sum{
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     System.out.println("enter any number");
     int num=sc.nextInt();
     int n=0;
     for(int i=1;i<=num;i++){
        n=n+i;
     }
     System.out.println(n);
    }
    }
