// String s1="Laptop";
// String s2="top";
// System.out.println(s1.substirng(0,3));
// boolean flag=false;
// int last=s1.length()-s2.length();
// for(int)

import java.util.*;
public class substring {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String substring = s.substring(0, 3);
        System.out.println(substring);
    }
}
