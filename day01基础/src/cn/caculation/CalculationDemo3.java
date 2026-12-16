package cn.caculation;

// 扩展运算符都有强制类型转换的功能，即等号右边的数据类型转换成等号左边的数据类型
/*
比较运算符，结果为布尔类型，即true或false
 */

import java.util.Scanner;

public class CalculationDemo3 {
    static void main(String[] args) {
        demo3();
    }

    public static void demo1(){
        int a=10;
        a+=10; //等号左右相加然后赋值
        a*=10;

        System.out.println(a);
    }

    public static void demo2(){
        byte a=10;
        a+=2;
        a++;
        a=(byte)(a+3);
        System.out.println(a);
    }

    public static void demo3(){
        Scanner sc= new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int a=sc.nextInt();
        System.out.println("请输入第二个整数：");
        int b=sc.nextInt();

        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a!=b);



    }
}
