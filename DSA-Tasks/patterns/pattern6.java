
class pattern6 {

    public static void main(String[] args) {
        int n = 7;
        int half = (n / 2) + 1;
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= n; c++) {
                if (r == 1 && ( c<=half|| c==n)||
                (c==half&&r<=n)||
                (r==half&&c<=n)||
                (r==n&&r<=half)||
                (r==n&&c>=half)||
                (c==n&&r<=half)||
                (c==1&&r>=half))
                {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}
