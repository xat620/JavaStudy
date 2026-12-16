package cn.loopLoop;

public class LoopDemo {

    static void main(String[] args) {
        demo7();
    }

    public static void demo1(){
        for(int i=0;i<10;i++){
            for(int j=0;j<10;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void demo2(){
        for(int i=0;i<6;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void demo3(){
        for(int i=1;i<=9;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+"*"+i+"="+i*j+"\t");
            }
            System.out.println();
        }
    }

    public static void demo4(){
        for(int i=9;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+"*"+i+"="+i*j+"\t");
            }
            System.out.println();
        }
    }

    public static void demo5(){
        /*
        求1000以内的所有质数
         */
        for(int i=2;i<=1000;i++){
            int count=0;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                System.out.println(i);
            }
        }
    }

    public static void demo6(){
        /*
        白文百鸡：
        拿100文，买100只鸡，钱也刚好花完。
        公鸡5文一只，母鸡3文一只，小鸡1文3只
         */
        for(int rooster=0;rooster<=20;rooster++){
            for(int hen=0;hen<=33;hen++){
                int chick=100-rooster-hen;
                if(chick%3==0){
                    if(rooster*5+hen*3+chick/3==100){
                        System.out.println("公鸡："+rooster+"只，母鸡："+hen+"只，小鸡："+chick+"只");
                    }
                }
            }
        }
    }

    public static void demo7(){
        /*
        拿整100换零钱，商店有20，10，5，求方案
         */
        for(int twenty=0;twenty<=5;twenty++){
            for(int ten=0;ten<=10;ten++){
                int five=100-twenty*20-ten*10;
                if(five%5==0&&five>=0){
                    System.out.println("20元："+twenty+"个，10元："+ten+"个，5元："+five/5+"个");
                }
            }
        }
    }
}
