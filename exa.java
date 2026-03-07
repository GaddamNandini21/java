// class rec{
//     void rec(int num) {
//         if(num>=10){
//             return;
//         }
//         System.out.println(num);
//         rec(num+1);
//     }
//     public static void main(String[] args){
//         rec ob = new rec();
//         ob.rec(1);
//     }
// }


// class exa{
//     int rec(int num) {
//         if(num<=1){
//             return num;
//         }
//         return rec(num-1)+rec(num-2);
//     }
//     public static void main(String[] args) {
//         exa ob = new exa();
//         for(int i=0;i<10;i++)
//             System.out.println(ob.rec(i));
//     }
// }

class exa {
    void recA(int num) {
        if(num>10){
            return;
        }
        System.out.println(num);
        recB(num+1);
    }
    void recB(int num){
        if (num>10){
            return;
        }
        System.out.println(num);
        recA(num+1);
    }
    public static void main(String[] args) {
        exa ob = new exa();
        ob.recA(1);
    }
}
