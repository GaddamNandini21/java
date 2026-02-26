// import java.util.Scanner;
// public class matrix{
// public static void main(String[] args){
// int array[][] = new int[4][4];
// int new_arr[][]= new int[3][];
// new_arr[0]=new int[2];
// new_arr[1]=new int[6];
// new_arr[2]=new int[3];
// Scanner sc=new Scanner(System.in);
// for(int i=0;i<new_arr.length;i++){
//     for (int j = 0; j< new_arr.length;j++){
//         new_arr[i][j]=sc.nextInt();
//     }
//     // int value=sc.nextInt();
//     // new_arr[i]=new int[value];
// }
// for (int i=0;i<new_arr.length; i++){
//     for (int j=0; j<new_arr[i].length;j++){
//         System.out.print(new_arr[i][j]+" ");
//     }
//     System.out.println();
// }
// System.out.println(new_arr[0].length);
// System.out.println(new_arr[1].length);
// System.out.println(new_arr[2].length);
// }
// }

import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {

        int new_arr[][] = new int[3][];

        new_arr[0] = new int[2];
        new_arr[1] = new int[6];
        new_arr[2] = new int[3];

        Scanner sc = new Scanner(System.in);

        // Input
        for (int i = 0; i < new_arr.length; i++) {
            for (int j = 0; j < new_arr[i].length; j++) {   // ✅ FIXED
                new_arr[i][j] = sc.nextInt();
            }
        }

        // Output
        for (int i = 0; i < new_arr.length; i++) {
            for (int j = 0; j < new_arr[i].length; j++) {
                System.out.print(new_arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println(new_arr[0].length);
        System.out.println(new_arr[1].length);
        System.out.println(new_arr[2].length);

        sc.close();
    }
}
