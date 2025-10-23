import java.util.Scanner;
public class Pattern{
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sp=n-1;
        int st=1;
        for (int r = 1; r <= n; r++) {          
            for (int col = 1; col <sp; col++) {
                System.out.print(" ");
            } 
            int num=0;
             for (int col = 0; col <st; col++) {
                 if(col<=st/2){//given number diveded into half
                 num++;//upto half column increases number
                  } else num--;//from decreases
                 System.out.print(num);
            } 
            sp--;
            st=st+2;
            System.out.println();
        }
        sc.close();
    }
}
