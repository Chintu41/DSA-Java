// class Methodoverloading{
//     public void chintu(String crush1){
//         System.out.println("chintu have crush"+crush1);
//     }
//     public void chintu(String crush1,String crush2){
//         System.out.println("chintu have crush"+crush1+"and"+crush2);
//     }
//     public static void main(String[] args){
//         Methodoverloading crush=new Methodoverloading();
//         crush.chintu("pinky");
//         crush.chintu("divya","pinky");
//     }

// }
class Sai {
    void Sum() {
        System.out.println("Sum");
    }
}
class Chintu extends Sai {
    void Sum() {
        super.Sum();
        System.out.println("Chintu");
    }
}
class Santhu {
    public static void main(String[] args) {
        Sai s = new Chintu();
        s.Sum(); // Calls the overridden method in Chintu
    }

}