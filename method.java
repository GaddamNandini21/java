// import java.util.*;
// public class method {
//     void display(){
//         System.out.println("disp");
//         return;
//     }
//     int play() {
//         return 10;
//     }
//     double walk(int km) {
//         return km+10;
//     }
//     void speak(int time) {
//         System.out.println(time);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         method m = new method();
//         m.display();
//     }
// }

import java.util.*;

class method{
    static int price=10;
    int gst = 2;
    static void display(){
        System.out.println(price + gst);
        return;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        method ob=new method();
        ob.display();
    }
}