package cn.choose;

import java.util.Scanner;

/*
switch(变量):{
case 值：
什么
break;
case 值2：
什么
break；
。。。。。。
default：
什么
break；

1.switch：byte,short,char,int,String
2.case后面值不能重复，且值为常量
3.break如果没写，会出现穿透
4.default语句可以放到任何合理的位置
5.jdk12，优化switch结构，不用加break
switch(表达式）{
case 值1，值2，。。。。。->{语句体；}
case 值3，值4，。。。。。->{语句体；}
。。。。。。
default->{语句体；}
}
 */
public class SwitchDemo {
    public static void main(String[] args) {
    }

    public static void demo1(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入今天星期的编号");
        int week=sc.nextInt();

    }
}
