import java.util.Scanner;

public class anagram{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Arrays.sort(s);
        String first=s[0];
        String second=s[s.length-1];
        int count=0;
        for(int i=0;j=0;i<first.length();i++,j++);{
            if(first.charAt(i)==second.charAt(j)){
                count++;
            }else{
                break;
            }
        }
        if(count==0)return "";
        else return first.substirng(0,count);
    }
}