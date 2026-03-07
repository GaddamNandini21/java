class Array{
    public static void main(String[] args){
        List<Integer>al=new LinkedList<Integer>();
        LinkedList<Integer> al = new LinkedList<Integer>();
        LinkedList<Integer> al2 = new LinkedList<>

        al.add(12);
        al.add(53);
        al.add(77);
        al.add(96);
        al.addFirst(3);
        al.addLast(99);
        al.removeFirst();
        al.removeLast();
        System.out.println(al);
        System.out.println(al);
        System.out.println(al.indexOf(53));
        System.out.println(al.set(1, 78));
        System.out.println(al.get(1));
        System.out.println(al.isEmpty());
        System.out.println(al.contains(77));
        System.out.println(al.toString());
        System.out.println(al);
        System.out.println(al.remove(0));
        System.out.println(al);
    }
}