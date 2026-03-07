import java.util.*;

class map {
    public static void main(String[] args){
        HashMap<Integer,String> al = new HashMap<Integer,String>();

        al.put(1, "Navya");
        al.put(2,"Gaddam");
        al.put(3,"Dhubadhi");
        al.put(2,"jjj");
        al.put(5,"Rangaraju");

        System.out.println(al.get(1));  //key
        System.out.println(al.get(3));  //key
        System.out.println(al.get(5));  //key
        System.out.println(al.get(2));  //key

        for(int i: al.keySet()){
            System.out.println(i);
        }

        for(String s : al.values()){
            System.out.println(s);
        }

        for(Map.Entry<Integer,String> es : al.entrySet()) {
            System.out.println(es.getKey()+" : "+es.getValue());
        }
    }
}