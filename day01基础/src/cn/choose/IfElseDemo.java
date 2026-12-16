package cn.choose;

import java.util.Scanner;

public class IfElseDemo {

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入体重：");
        double weight=sc.nextDouble();
        System.out.println("请输入身高：");
        double height=sc.nextDouble();
        System.out.println("请输入年龄：");
        int age=sc.nextInt();
        System.out.println("请输入性别（男为1，女为2）：");
        int gender=sc.nextInt();
        double bmr=bmr(weight,height,age,gender);
        System.out.println("您的基础代谢率为："+bmr);
    }

    public static double bmr(double weight,double height,int age,int gender){
        double bmr;
        if(gender==1){
            bmr=10*weight+6.25*height-5*age+5;
        }else{
            bmr=10*weight+6.25*height-5*age-161;
        }
        return bmr;
    }

}
