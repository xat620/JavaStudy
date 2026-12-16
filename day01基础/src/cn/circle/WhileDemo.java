package cn.circle;

public class WhileDemo {
    public static void main(String[] args) {
        demo5();
    }

    public static void demo1(){

        int i=1000;
        int count=0;
        while(i<=9999){
            int a=i%10;
            int b=i/10%10;
            int c=i/100%10;
            int d=i/1000%10;
            if(a==d&&b==c){
                System.out.print(i+" ");
                count++;
                if(count%5==0){
                    System.out.println();
                }
            }
            i++;
        }
    }

    public static void demo4(){
        double paper =0.0001;
        double mount=8848.86;
        int count =0;
        while(paper<=mount){
            paper*=2;
            count++;
            System.out.println("目前第"+count+"次，厚度为"+paper);
        }
        System.out.println("次数为："+count+"，纸张厚度为："+paper);
    }

    public static void demo5(){
        double money=100000;
        double rate=0.017;
        double expect=money*2;
        int count=0;
        while(money<=expect){
            money=money+money*rate;
            count++;
            System.out.println("第"+count+"年，现在有"+money);
        }
        System.out.println("第"+count+"年，翻倍，目前有"+money);
    }
}
