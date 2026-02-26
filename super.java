//create parent class A and child class B. B has two constructora:B() calls
//  this 10() and B(int i) calls super().A() prints "A". B (int i) prints "B".

class A{
    A(){
        System.out.println("A");
    }
}
class B extends A{
    B(){
        this (10);
    }
    B(int i){
        super();
        System.out.println("B");
    }
}
class Basic {
    public static void main(String[] args){
    B ob = new B();
    }
}



