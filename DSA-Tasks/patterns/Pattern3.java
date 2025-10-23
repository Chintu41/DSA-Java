
import java.util.Scanner;

class Pattern3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number:");
        int n = sc.nextInt();
        for (int r = 0; r < n; r++) {
            for(int c=0;c<n;c++){
                if(c%2==1){
                    System.out.print("1"+" ");
                }else{
                    System.out.print("0"+" ");
                }
            }
            System.out.println();
        }
    }
}

