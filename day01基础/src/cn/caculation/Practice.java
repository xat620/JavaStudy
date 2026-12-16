package cn.caculation;

import java.util.Scanner;

/*
水仙花数：一个三位数，其各位数字立方和等于该数本身。例如：153是一个水仙花数，因为1^3 + 5^3 + 3^3 = 153。
 */
public class Practice {
    static void main(String[] args) {
        demo2();
    }
    public static void demo1() {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个四位数：");
        int num=sc.nextInt();
        int a=num%10; //个位
        int b=num/10%10; //十位
        int c=num/100%10; //百位
        int d=num/1000%10; //千位
        String result= a==d && b==c ?num+"对称":num+"不对称";
        System.out.println(result);

    }

    public static void demo2(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个三位数：");
        int num=sc.nextInt();
        int a=num%10;
        int b=num/10%10;
        int c=num/100%10;
        String result=a*a*a+b*b*b+c*c*c==num?num+"是水仙花数":num+"不是水仙花数";
        System.out.println(result);
    }
}
