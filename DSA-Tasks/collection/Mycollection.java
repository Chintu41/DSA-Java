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

class Mycollection {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> al = new ArrayList<>();
        while (true) {
            System.out.print("enter name:");
            String name = sc.nextLine();
            System.out.print("enter rollno:");
            int rollno = sc.nextInt();
            sc.nextLine();
            if (rollno == -1) {//stops when gives -1 
                break;
            }
            Student st = new Student(name, rollno);
            al.add(st);
        }
//display all students 
        System.out.println("all students");
        for (int idx = 0; idx < al.size(); idx++) {
            Student st = al.get(idx);
            Student std = al.get(idx);
            System.out.println("name" + st.name + " " + "rollNo:" + st.rollno);
        }
//seraching name by rollno
        System.out.println("enter rollno to search:");
        int searchrollNo = sc.nextInt();
        sc.nextLine();
        boolean found = false;
    for(int i=0;i<al.size();i++){
        Student st=al.get(i);
        if (st.rollno == searchrollNo) {
            System.out.println("found rollno:NAME:" + st.name + "rollno:" + st.rollno);
            found = true;
            break;
        }
        else{
            System.out.println("not found");
        }
    }
    //update roll number
    System.out.println("enter number for update");
    int updaterollno=sc.nextInt();
    sc.nextLine();
    System.out.println("enter the name ");
    String name=sc.nextLine();
    boolean updated=false;
    for (int i = 0; i < al.size(); i++) {
            Student st = al.get(i);
            if (st.rollno == updaterollno) {
                al.set(i, new Student(name, updaterollno));
                updated = true;
                break;
        }
   
    }
    System.out.println("after update");
    for(int i=0;i<al.size();i++){
        Student st=al.get(i);
System.out.println("updated->name "+st.name+"rollno :"+st.rollno);
    }


///delete the rollno with name
    System.out.println("enter rollno to delete the student");
    int Rollno=sc.nextInt();
    sc.nextLine();
    for(int i=0;i<al.size();i++) {
    Student st=al.get(i);
        if(Rollno==st.rollno) {
            al.remove(i);
            System.out.println("student deleted successfully!"+Rollno);
        }
    }
     System.out.println("guven roll no is not found");
     for(int i=0;i<al.size();i++){
                Student st=al.get(i);
                System.out.println(st.name);
            }
}
}
