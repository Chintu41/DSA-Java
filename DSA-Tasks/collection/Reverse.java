import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
class Student{
    String name;
Student(String name){
    this.name=name;
}
}
 public class Reverse{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Stack<Student> sk=new Stack<>();
        ArrayList<Student> al=new ArrayList<>();
        while(true){
            System.out.println("Enter student name:");
            String name=sc.nextLine();
            if(name.equalsIgnoreCase("stop"))
            break;
            Student s=new Student(name);
            al.add(s); 
        }
        //pushing into stack
        for(int i=0;i<al.size();i++){
           sk.push(al.get(i));
           Student st=al.get(i);
        System.out.println("name:"+st.name);
        }
        if(!sk.isEmpty()){
            for(int i=0;i<al.size();i++){
                Student st=sk.pop();
                System.out.println(st.name);
            }
        }
        else{
            System.out.println("stack is empty");
        }
    }
}