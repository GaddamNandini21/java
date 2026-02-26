// Singleton Pattern using static:implement a Singleton class.Have a private static instance
// and a public static getinstace() mathod. The constructor is private.

class Singleton {
    private static Singleton instance;
    private Singleton() {
        // Prevent object creation from outside
    }
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
public class pattern{
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println(s1 == s2);
    }
}