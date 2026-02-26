// // import java.util.Scanner;
// // class Basic{
// //     public static void main(String[] args){
// //          Scanner sc = new Scanner(System.in);
// //         int i=0;
// //         for (System.out.print("1");i<5;System.out.print("+")) {
// //             System.out.println(i);
// //         i++;
// //         }
// //     }
// // }

// // import java.util.Scanner;
// // class Basic{
// //     public static void main(String[] args){
// //          Scanner sc = new Scanner(System.in);
// //         int i=0;
// //         // for (System.out.print("1");false;System.out.print("+"))
// //         for (System.out.print("1"); true; System.out.print("+")){
// //             System.out.println(i);
// //         i++;
// //         }
// //     }
// // }

// // import java.util.Scanner;
// // class Basic{
// //     public static void main(String[] args){
// //          Scanner sc = new Scanner(System.in);
// //         int i=0;
// //         do {
// //             System.out.println(i);
// //             i++;
// //         }while(false);
// //         }
// // }



// // public static void (String[]args){
// //     Scanner sc=new Scanner (System.in);

// //     bye:
// //     for(int i = 0;i<5;i++){
// //         for(int j=0;j<5;j++){
// //             if (i==0)
// //             break bye;
// //             System.out.println(i);
// //         }
// //     }
// // }

// import java.util.Scanner;
// class Basic{
// public static void (String[]args){
//     Scanner sc=new Scanner (System.in);

//     bye:
//     for(int i = 0;i<5;i++){
//         for(int j=0;j<5;j++){
//             if (i==0)
//             continue bye;
//         }System.out.println(i);
//         }
//     }
// }

import java.util.Scanner;

public class loops {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int count = 0;   // number of primes printed
        int num = 2;     // starting number

        outer:  // label for outer loop
        while (count < N) {

            boolean isPrime = true;

            // inner loop for checking factors
            for (int i = 2; i <= num / 2; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;   // normal break (factor found)
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }

            num++;
        }

        sc.close();
    }
}
