class Laptop{
    public void brand(){
        System.out.println("Laptop Brand:hp" );
    }
    public void ram(){
        System.out.println("Ram:16gb");
    }
    public void processor(){
        System.out.println("Processor:i7");
    }
    public static void main(String[] args){
        System.out.println();
        Laptop a=new Laptop();
        a.brand();
        a.ram();
        a.processor();
    }
}