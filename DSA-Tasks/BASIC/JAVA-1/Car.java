class Car{
    public void brand(){
        System.out.println("Car Brand:telsa");
    }
    public void model(){
        System.out.println("Car Model:Model S");
    }
    public void price(){
        System.out.println("Car Price:80000");
    }
    public static void main(String[] args){
        System.out.println();
        Car a=new Car();
        a.brand();
        a.model();
        a.price();
    }
}