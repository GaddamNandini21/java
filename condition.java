 import java.util.Scanner;
class Basic{
    public static void main(String[] args){
        Basic ob = new Basic();
        int mobile=30_000;
        switch(mobile) {
            default: System.out.println("default");
            case 10000: System.out.println("10000");
            case 20000: System.out.println("30000");
            case 30000: System.out.println("40000");
            // default: System.out.println("default");
        }
    }
}


import java.util.Scanner;
class Basic{
    public static void main(String[] args){
        Basic ob = new Basic();
        // if (30<5)
        if(true)  {
            System.out.println("30");
        }else{
            // if(20>40) 
            if (true)
              System.out.println("40");
            // System.out.prinltn("else");
            //   else if (20<40)
                System.out.println("20");}
    }
}

import java.util.Scanner;
class Basic{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num1=sc.nextInt();
        char out = (num1>=90)?'A':(num1>=80)?'B':(num1>=70)?'C':(num1>=60)?'D':'F';
        System.out.println(out);
    }
}

import java.util.Scanner;

class Basic{
    public static void main(String[] args){
        Basic ob = new Basic();
        int num1 = 20, num2 = 30;
        System.out.println(num1++>num2-- && ++num1>num2++);
        System.out.println(num1);
        System.out.println(num2);
    }
}

import java.util.Scanner;

class Basic{
    public static void main(String[] args){
        Basic ob = new Basic();
        int num1 = 20,num2 = 30;
        System.out.println(num1++ + ++num1);
        System.out.println(num1-- - --num1);
    }
}
