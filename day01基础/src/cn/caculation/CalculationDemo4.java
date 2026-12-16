package cn.caculation;

import java.util.Scanner;

public class CalculationDemo4 {
    /*
    逻辑运算符，与、或、非
    双语运算符有短路现象
    三元运算符 ： 条件？表达式1：表达式2；
     */
    static void main(String[] args) {
        demo3();
    }

    public static void demo1() {
        int a = 10;
        int b = 20;
        System.out.println(a > 10 & b < 20);
        System.out.println(a > 10 | b < 20);
        System.out.println(a > 10 ^ b < 20); //异或
        System.out.println(!(a > 10));
    }

    public static void demo2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int a = sc.nextInt();
        System.out.println("请输入第二个整数：");
        int b = sc.nextInt();

        int result = a > b ? a : b;
        System.out.println(result);
    }

    public static void demo3() {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int a=sc.nextInt();
        System.out.println("请输入第二个整数：");
        int b=sc.nextInt();
        System.out.println("请输入第三个整数：");
        int c=sc.nextInt();
        int result=a>b?(a>c?a:c):(b>c?b:c);
        System.out.println(result);
    }
}
