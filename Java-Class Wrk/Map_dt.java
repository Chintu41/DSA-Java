import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
class Map_dt{
     String name;
     int tckNo;

    public Map_dt(String name, int tckNo) {
        this.name = name;
        this.tckNo = tckNo;
    }
    public static void main(String[] args){
        Map<Integer,String> mp= new HashMap<>();
        Scanner sc=new Scanner(System.in);
        while(mp.size()<4){
             System.out.print("Enter any ticket No:");
            int tckNo=Integer.parseInt(sc.nextLine());
            System.out.print("Enter any name");
            String name=sc.nextLine();
            mp.put(tckNo, name); 
            mp.putIfAbsent(21,"sai");
            mp.getOrDefault(12,"nampelly");
        }
        System.out.println(mp);
    }

}   