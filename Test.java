// parent had void who() printing "parent" .child overrrides who() to print "child"
//.A method in child, test(), calls this.who() and super.who().

// class Parent {
//     void who() {
//         System.out.println("parent");
//     }
// }
// public class TestSuperThis extends Parent {
//     @Override
//     void who() {
//         System.out.println("child");
//     }
//     void test() {
//         this.who();   // Calls child version
//         super.who();  // Calls parent version
//     }
//     public static void main(String[] args) {
//         TestSuperThis obj = new TestSuperThis();
//         obj.test();
//     }
// }

class Parent {
    void who() {
        System.out.println("parent");
    }
}
public class TestSuperThis extends Parent {

    @Override
    void who() {
        System.out.println("child");
    }

    void test() {
        this.who();   // Calls child version
        super.who();  // Calls parent version
    }

    public static void main(String[] args) {
        TestSuperThis obj = new TestSuperThis();
        obj.test();
    }
}
