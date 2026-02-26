class Animal{
    void speak(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    void speak(){
        super.speak(); //calling parents class method
        System.out.println("dog barks");
    }

class superkey{
    public static void main(String[] args){
        Dog ob = new Dog();
        ob.speak();
    }
}