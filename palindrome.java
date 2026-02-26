// import java.util.Scanner;
// public static void main(String[] args)
//     public class palindrome{
// Scanner sc=new Scanner(System.in);
// String s="level";
// int l=0,r=s.length()-1;
// boolean flag = true;
//     while(l<=r){
//        if(s.charAt(l)!=s.charAt(r)){
//           flag=false;
//              break;
//     }
//     l++;
// r--;
// }
// System.out.println(flag);
//     }

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "level";

        int l = 0, r = s.length() - 1;
        boolean flag = true;

        while (l <= r) {
            if (s.charAt(l) != s.charAt(r)) {
                flag = false;
                break;
            }
            l++;
            r--;
        }

        System.out.println(flag);
    }
}