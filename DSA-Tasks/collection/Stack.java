import java.util.Scanner;
import java.util.Stack;

class BookStack {
    public static void main(String[] args) {
        Stack<String> BookStack = new Stack<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter book names:");
    //pushing elements
        while (true) {
            String book=sc.nextLine();
            if(book.equalsIgnoreCase("stop  ")){
                break;
            }
            BookStack.push(book);
        }   
        System.out.println("books:"+BookStack);

//poping element

        if(!BookStack.isEmpty()){
    String poped=BookStack.pop();
         System.out.println("poping book name:"+poped);
        }
        else{
            System.out.println("Nothing to pop stack is empty");
        }
        //peeked element
        if(!BookStack.isEmpty()){
        String peeked=BookStack.peek();
        System.err.println("peeked name:"+peeked);
        }else{
            System.out.println("STACK IS EMPTY");
        }

        //
        boolean empty=false;
        if(!BookStack.isEmpty()){
        System.out.println(empty);
        }
        else{
            empty=true;
            System.out.println(empty);
        }
        }

    }   