import java.util.*;
class obj {
    class test{
        void display() {
            System.out.println("disp");
        }
        }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            metexp m = new metexp();
            metexp.test obj = m.new test();
            obj.display();
        }
    }



