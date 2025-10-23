class Book{
    public static void main (String[] args){
        Scanner sc=new Scanner("Java Basices","james gosling",500);
        System.out.println(sc);
    }
}
class Scanner{
    String tittle;
    String name;
    int price;                                  
    public Scanner(String tittle,String name,int price){
        this.tittle=tittle;
        this.name=name;
        this.price=price;
    }
    public String toString(){
        return "Book tittle:"+this.tittle+"\n"+"book name:"+this.name+"\n"+"this.price:"+this.price;
    }
}