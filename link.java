import java.util.*;

class link {
    public static void main(String[] args) {

        LinkedHashSet<Integer> al2 = new LinkedHashSet<Integer>();

        al2.add(10);
        al2.add(20);
        al2.add(10);   // duplicate (will not store)

        System.out.println(al2);
        System.out.println(al2.contains(10));
        System.out.println(al2.remove(10));
        System.out.println(al2);
        System.out.println(al2.isEmpty());
        System.out.println(al2.size());

        Iterator<Integer> ali = al2.iterator();
        while(ali.hasNext()){
            System.out.println(ali.next());
        }
    }
}