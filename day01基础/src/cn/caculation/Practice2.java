package cn.caculation;

import java.util.Scanner;

public class Practice2 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入身高，cm为单位");
        double height=sc.nextDouble();
        System.out.println("请输入体重，kg为单位");
        double weight=sc.nextDouble();
        System.out.println("请输入性别，男为1，女为2");
        int sex=sc.nextInt();
        System.out.println("请输入年龄");
        int age=sc.nextInt();
        System.out.println("BMI指数为："+demo3(height,weight));
        System.out.println("基础代谢率为："+demo3(height,weight,sex,age));
    }

    public static double demo3(double height,double weight) {

        double h=height/100;
        double bmi=weight/(h*h);
        return bmi;
    }

    public static double demo3(double height,double weight,int sex,int age){

        double result= sex==1?10*weight+6.25*height-5*age+5:10*weight+6.25*height-161;
        return result;
    }
}
