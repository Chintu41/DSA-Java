class Pattern9{
    public static void main(String[] args) {
        int n=7;
        int sp=n-1;
        for(int r=1;r<=n;r++){
            for(int c=r;c<=sp;c++){
                System.out.print(" ");
            }
            int num=0;
            for(int c=0;c<r;c++){
                if(c<=n/2){
                   num++; 
                }else num--; 
                System.out.print(num);
            }
              System.out.println();
        }
    }
}