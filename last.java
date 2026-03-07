import java.util.*;
class last{
    public static void main(String[] args) {
        ArrayDeque<Integer> al = new ArrayDeque<Integer>();
        //normal queue operation
        al.addLast(10);
        System.out.println(al);
        al.add(20);
        System.out.println(al);
        al.removeFirst();
        System.out.println(al);
        //dequeue operations (list methods also able to access)
        al.addFirst(5);
        al.removeLast();
    }
}