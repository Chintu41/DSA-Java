import java.util.Scanner;
class Pattern5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rval=1;
        int rv1=1;
        int rv2=(n*2)-rv1;
        for(int r=1;r<=n;r++){
            int cval=rval;
              boolean b=true;
            for(int c=1;c<=n;c++){
                System.out.print(cval+" ");
                if(b){
                    cval+=rv2;
                    b=false;
                }else{
                    cval+=rv1;
                    b=true;
                }
            }
           System.out.println();
            rval+=1;
            rv2-=2;
            rv1+=2;
        } 
    }
}