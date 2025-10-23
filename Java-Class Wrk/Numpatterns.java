import java.util.Scanner;
class Numpatterns {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any number");
        int n = sc.nextInt();
        int rval = 1;
        for (int i = 1; i <= n; i++) {
                    int col=rval;
                     for(int c=1;c<=n;c++){
                        System.out.print(col);
                           System.out.print(" ");
                        col +=n;
                             }
            System.out.println(rval);
            rval += 3;
        }
    }
}
