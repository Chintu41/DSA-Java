import java.util.Scanner;
class Pattern2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=1;
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        for(int i=0;i<rows;i++){
            if(i%2==0){
                for(int j=1;j<=cols;j++){
                    System.out.print(num+" ");
                    num++;
                }
            }else{
                int temp=num+cols-1;
                for(int j=1;j<=cols;j++){
                    System.out.print(temp+" ");
                    temp--;
                    num++;
                }
            }
             System.out.println();
        }

    }
}