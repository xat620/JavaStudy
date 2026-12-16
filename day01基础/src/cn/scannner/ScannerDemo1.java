package cn.scannner;

import java.util.Scanner;

public class ScannerDemo1 {
    static void main(String[] args) {
        demo3();
    }

    public static void demo1(){
        Scanner sc =new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int a=sc.nextInt();
        System.out.println(a);
    }

    public static void demo2(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个小数：");
        double d=sc.nextDouble();
        System.out.println(d);
    }

    public static void demo3(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入字符串：");
        String d=sc.next();
        System.out.println(d);
    }

}
