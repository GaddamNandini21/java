import java.util.Scanner;
class Basic{
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int num;
         for(;true;){
            num= sc.nextInt();
            if(num==10){
                System.out.println("you got it...");
            }
         }
    }
}