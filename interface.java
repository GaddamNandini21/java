interface Laptop1{
    default void display(){
        System.out.println("abs");
    }
    static void display12(){
        System.out.println("abs");
    }
    void print();// default abstract
}
interface Laptop2{
    void print1();
}
class a{

}
class Basic extends a implements Laptop1,Laptop2{
   public void print(){
    System.out.println("basic");
   }
   public void print1(){
    System.out.println("basic1");
   }
public static void main(String [] args){
    Basic ob = new Basic();
    ob.print();
    ob.display();
    ob.print1();

    Laptop1.display12();
    }
}
