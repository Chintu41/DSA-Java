import java.util.Scanner;
public class Largest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int max=0;
        System.out.print("enter n values:");
        int n=sc.nextInt();
        System.out.println("enter the numbers:");
        for(int i=1;i<=n;i++){
            int current=sc.nextInt();
            if(current>max){
                max=current;
            }
        }
        System.out.println("the largest number"+max);
    }

}