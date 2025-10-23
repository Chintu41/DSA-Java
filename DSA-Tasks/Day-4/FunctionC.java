//: Function with Parameters & No Return Type
public class FunctionC{
    public void printTable(){
        int n=5;
        for (int i = 1; i < 10; i++) {
            System.out.println("table of 5"+"*"+i+"="+n*i);
        }
    }
    public static void main(String[] args) {  
        FunctionC obj=new FunctionC();
        obj.printTable();
         
    }
}
