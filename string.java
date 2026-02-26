import java.util.*;
public class string{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1="nandhinan";
        String s2="dhi";
        int index=-1;
        if(s2.length()>s1.length()){
            System.out.println(-1);
                }
                int last=s1.length()-s2.length();
                for(int i=0;i<s1.length();i++){
                    if(i<=last && s2.equals(s1.substring(i,i+s2.length())))
                    index=i;
                    break;
                }
    System.out.println(index);
    }
}
