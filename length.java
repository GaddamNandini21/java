import java.util.Scanner;

public class length{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s="dell";
        char ch[]=s.tocharArray();
        System.out.println(ch[0]);
        System.out.println(ch[1]);
        System.out.println(Arrays.toString(ch));
        int count=0;
        for(char c:s.tocharArray())
          count++;
    System.out.println(count);
}
}


// import java.util.Scanner;
// import java.util.Arrays;

// public class length {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         String s = "dell";

//         char ch[] = s.tocharArray();  
//         System.out.println(ch[0]);
//         System.out.println(ch[1]);
//         System.out.println(Arrays.toString(ch));

//         int count = 0;
//         for(char c:s.tocharArray())
//             count++;

//         System.out.println(count); 
//     }
// }