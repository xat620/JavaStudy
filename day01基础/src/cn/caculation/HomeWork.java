package cn.caculation;

import java.util.Scanner;

public class HomeWork {
    static void main(String[] args) {
        bmi();
    }

    public static void demo1() {
        int total = 24 + 8 + 3;
        double result1 = total >= 30 ? total * 0.8 : total;

        double result2 = 16 + 8 + 3;

        double res = result1 < result2 ? result1 : result2;

        System.out.println(res);
    }

    public static void demo2() {
        int fish=24;
        int peanut=8;
        int rice=3;
        int fishLow=16;
        int total=fish+peanut+rice;
        double result1 = total >= 30 ? total * 0.8 : total;

        double result2=fishLow+peanut+rice;

        double res = result1 < result2 ? result1 : result2;

        System.out.println(res);

    }

    public static void demo3(){
        int red=21;
        int gre=24;
        red=red*2+3;
        gre=gre*2;
        String res= red==gre? "一样多" : "不一样多";
        System.out.println(res);
    }

    public static void demo4(){
        Scanner sc= new Scanner(System.in);
        System.out.println("请输入父亲身高：");
        double man=sc.nextDouble();
        System.out.println("请输入母亲身高：");
        double woman=sc.nextDouble();

        double son=(man+woman)*1.08/2;
        double daughter=(man*0.923+woman)/2;

        System.out.println("儿子身高为："+son+"女儿身高为："+daughter);
    }

    public static void demo5(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入密码：");
        int password=sc.nextInt();
        String res=password==111111?"密码正确":"密码错误";
        System.out.println(res);
    }

    public static void bmi(){
        double weight=67;
        double height=1.78;

        double bmi=weight/(height*height);

        if(bmi<18.5) System.out.println("偏瘦");
        else if(bmi>=18.5 && bmi<24) System.out.println("正常");
        else if(bmi>=24 &&bmi<28) System.out.println("超重");
        else System.out.println("肥胖");

    }

}
