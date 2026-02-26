class Thing {
    private static int count = 0;

        Thing() {
        count++;
    }

    public static int getCount() {
        return count;
    }
    public static void main(String[] args) {
        Thing t1 = new Thing();
        Thing t2 = new Thing();
        Thing t3 = new Thing();
        Thing t4 = new Thing();

        System.out.println("Total objects created: " + Thing.getCount());
    }
}


// create a rectangle class.Add a method scsle (double factor) that does not modify the current object, but instead returns a new rectangle object with scaled dimensions.
