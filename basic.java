import java.util.Scanner;
class Basic{
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int num=0;
         int sum=0;
         do{
            num=sc.nextInt();
            sum+=num;
         }while(num!=0);
         System.out.println(sum);
    }
}



