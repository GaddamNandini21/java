// import java.util.Scanner;
// public static void main(String[] args){

// }
// class make{
//     String make;
//     String model;
//     int year;
//     car(String make,String model, int year){
//         this.make=make;
//         this.model=model;
//         this.year=year;
//     }
//     void display(){
//         System.out.println("year: "+year+" Make: "+make+" Model: "+model+"");
//     }
// }
// class Basic{
//     public static void main(String[] args){
//         Scanner sc= new Scanner();
//         Car ob = new Car("Toyota","Corolla", 2021);
//         ob.display();
//         Car ob1 = new Car("Ford", "Mustang", 1969);
//         ob1.display();
//         Car ob2=new Car("Honda","civic",2023);
//         ob2.display();
//         }
// }

public class make {
    int year;
    String make;
    String model;
    public make(int year,String make,String model){
        this.year=year;
        this.make=make;
        this.model=model;
    }
    void displayinfo(){
        System.out.print("year:"+year+",");
        System.out.print("make:"+make+",");
        System.out.print("model:"+model); 
    }
    public static void main(String[] args) {
        car c1=new car(2020,"Toyota","Corolla");
        c1.displayinfo();
    }
    
}