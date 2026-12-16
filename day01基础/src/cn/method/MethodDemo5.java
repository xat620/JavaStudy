package cn.method;

import java.util.Scanner;

public class MethodDemo5 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入两个数字：");
        int a=sc.nextInt();
        int b=sc.nextInt();
        sum(a,b);
    }

    public static void sum(int a,int b){
        int sum=a*b;
        System.out.println(sum);
    }
}
