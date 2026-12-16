package cn.caculation;

import java.util.Scanner;

//ctrl shitf +/-  展开方法/折叠方法

public class CalculationDemo2 {
    static void main(String[] args) {
        demo2();
    }

    public static void demo1() {
        //1.创建键盘录入对象
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int a = sc.nextInt();
        System.out.println("请输入第二个整数：");
        int b = sc.nextInt();
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
    }

    public static void demo2() {
        System.out.println(10 + 1 + "2");

        System.out.println("10" + 1 + 3);

        System.out.println('a' + 1);

        System.out.println('a' + "1");

        System.out.println('a' + 'a' + 1 + "2");
    }

    public static void demo3() {
        int a = 10;
        int b = a++ + ++a; //22  a=12
        int c = a++ / b-- + --b + a;  //12/22 + 20 + 13

        System.out.println(a); // 13
        System.out.println(b); //20
        System.out.println(c); // 33
    }

    public static void demo4(){
        int a=10;
        int b=a-- + a--;  //10+9=19 a=8
        int c=b++ * a-- + a/ --a;  // 19*8+ 7/6=152+1=153       a=7 b=20
        System.out.println(a); //6
        System.out.println(b); //20
        System.out.println(c); //153
    }

    public static void demo5(){
        int a=10;
        a=a++;
        System.out.println(a);
    }

    public static void demo6(){
        System.out.println("请输入一个三位整数：");
        Scanner sc=new Scanner(System.in);
        int number = sc.nextInt();
        int a=number%10; //个位
        int b=number/10%10; //十位
        int c=number/100%10; //百位

        System.out.println("个位是："+a+"十位是："+b+"百位是："+c);

    }
}
