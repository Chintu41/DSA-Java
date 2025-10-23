import java.util.Scanner;
class Marks{
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
      int a;
       System.out.print("enter your marks:");
      a=sc.nextInt();
     if(a>=90 && a<=100){
        System.out.print("A+");
     }
      if(a>=70 && a<=90){
        System.out.print("A");
     }
      if(a>=70 && a<=50){
        System.out.print("B+");
     }
      if(a>35 && a<=50){
        System.out.print("A");
     }
           if(a==35){
        System.out.print("c");
    }
    else{
        System.out.print("Fail");
    }
}
}