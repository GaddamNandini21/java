import java.util.*;
class inher{
    int amount = 50_000;
    String name = "ASUS";
    inher(){
        System.out.println("laptop");
    }
    void display() {
        System.out.println(name);
        System.out.println(amount);
    }
}
class Dell extends inher{
    Dell(){
        System.out.println("Dell");
    }
}
class Basic{
    public static void main(String[] args) {
        Dell obj = new Dell();
        System.out.println(obj.name); 
        System.out.println(obj.amount);
        obj.display();
    }
}
