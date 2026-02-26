class MathUtils {
    int add(int a, int b) {
        return a + b;
    }
    static int multiply(int a, int b) {
        return a * b;
    }
    public static void main(String[] args) {
        MathUtils obj = new MathUtils();   // create object for instance method
        int sum = obj.add(5, 3);           // calling instance method
        int product = MathUtils.multiply(5, 3);  // calling static method
        System.out.println("Addition: " + sum);
        System.out.println("Multiplication: " + product);
    }
}
