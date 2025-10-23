import java.util.ArrayList;
import java.util.Scanner;
class Student {
    String name;
    int rollno;
    Student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
}
public class Arraylist{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> al = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter name:");
            String name = sc.nextLine();
            System.out.print("Enter rollNo:");
            int rollNo = Integer.parseInt(sc.nextLine());
            Student n = new Student(name, rollNo);
            al.add(n);
        }
        for (int i = 0; i < al.size(); i++) {
            String cur = al.get(i).name;
            int current = al.get(i).rollno;
            System.out.print("name" + cur + "rollno"     + current);
        }
    }
}
