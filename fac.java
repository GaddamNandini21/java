public class fac{

    public static long fac(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Fac of " + n + " is: " + fac(n));
    }
}