class Anima {
    String dogname;
    Anima(String name) {
        dogname = name;
        System.out.println("Animal created");
    }
}
class Dog extends Anima {
    Dog(String name) {
        super(name);
        System.out.println("Dog created");
    }
}
class Basic{
    public static void main(String[] args){
        Dog ob = new Dog("Buddy");
    }
}