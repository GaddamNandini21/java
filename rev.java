import java.util.*;
public class rev{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[] s = {'h','e','1','1','o'};
        int l=0,r=s.length-1;
        System.out.println(Arrays.toString(s));
        while(l<=r){
            char temp=s[l];
            s[l]=s[r];
            s[r]=temp;
            l++;r--;
        }
        System.out.println(Arrays.toString(s));
    }
}
