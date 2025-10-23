import java.util.Scanner;
class Elseif{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         int age;
         String name;
        System.out.println("enter your name");
        name=sc.nextLine();
        System.out.print("enter your age:");
        age=sc.nextInt();
   if(name.isEmpty()){
    System.out.println("your are not entered name!");
   }
    else{
        System.out.println("hello"+name);
    }
     if(age>50){
        System.out.println("your are old");
        }
        else if (age>=18){
                System.out.println("your are young");
            }
        else if(age<18){
            System.out.println("your are teen");
        }
        else if (age<=0){
                System.out.println("your are baby");
                }
        else{
            System.out.println("you are not born");
                    }
                }
            }
