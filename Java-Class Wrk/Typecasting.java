 //implict conversion or widening conversion
 // converting a smaller type to a larger type size
/*  class Typecasting{
     public static void main(String[] args){
        byte u=127;
        short v=u;
        int w=v;
        long x=w;
        float y=x;
        double z=y;
    System.out.println(u);
    System.out.println(v);
    System.out.println(w);
    System.out.println(x);
     System.out.println(y);
    System.out.println(z);
                     


        
//Explict
//converting a larger type to a smaller type size
        double a=49.6;
        float b=(float)a;
        long c=(long)b;
        int d=(int)c;
        char e=(char)d;
        short f=(short)e;
        byte g=(byte)f;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);

//percentage
int scored_marks=949;
int actual_marks=1000;
float percentage=(float) scored_marks/actual_marks*100;
System.out.println(percentage);


//typepromotion
        byte ab=40;
        short bc=61;
        int cd=04;
        long ef=27;
        float gh=20.5f;
        double hi=49;
        char ij='h';
        System.out.println(ab+bc+cd+ef+gh+hi+ij);

    }
}
import java.util.*;
class Typecasting{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a number");
        int a= s.nextInt();
        System.out.println(a);
    }
}
*/

//explict upcasting

// import java.util.*;

// class Animal{
//     public void sound(){
//         System.out.println("Animal nakes sounds");
//     }
// }
// class Dog extends Animal
// {
//     public void makesound(){
//         System.out.println("santhu makes sound");
//     }
//     public void noise(){
//         System.out.println("santhosh");
//     }
// }
// class Typecasting{
//     public static void main(String[] args)
//     {
//         Animal s=new Dog();
//         Dog n=new Dog();
//         n.makesound();
//     }
// }
 
// explict downcasting
import java.util.*;
class School{
    public void Faculty(){
        System.out.println("hello hai im pinky");
    }
}
class Student extends School{
    public void Teach(){
      System.out.println("hello chintu");
}
}
class Typecasting{ 
    public static void main(String[] args){
//upcasting
        School school=new Student();
        school.Faculty();

//downcastinhg
    Student student=(Student)school;  
        student.Teach();
    }
}