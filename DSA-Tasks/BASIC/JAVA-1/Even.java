import java.util.Scanner;
class Even{
    public static void main(String[] args){
     Scanner st=new Scanner(System.in);
     System.out.print("enter any number:");
     int num=st.nextInt();
     int n=0;
     for(int i=1;i<=num;i++){
            n=n+i;
            System.out.println(n);
     }
           
    }
}