class Pattern10{
    public static void main(String[] args){
        int n=9;
        int sp=n-2;
        int rval=0;
        for (int r=0;r<n/2+1;r++)
            for(int c=1;c<=r;c++){
                System.out.print(c);
            }
            for(int s=1;s<=sp;s++)
            {
                System.out.print(" ");
            }
            for(int c=0;c>=1;c--){
                System.out.print(c);
            }
            sp-=1;
            rval++;
        System.out.println();
    }
    }
