package cn.circle;

import java.util.Random;
import java.util.Scanner;

public class Practice2 {
    static void main(String[] args) {
        demo3();
    }
    /*
    随机数：
    1.导包 import java.util.Random
    2.创建对象  Random r= new Random()
    3.使用其方法生成随机数
          int r.nextInt(int number)  生成一个0到num-1之间的数字
          int r.nextInt(int start,int end)  生成一个start到end-1之间的数字
     */

    public static void demo1() {
        Random r = new Random();
        for (int i = 1; i <= 100; i++) {
            int num = r.nextInt(1, 50);
            System.out.println(num);
        }
    }

    public static void demo2(){
        //猜数字小游戏
        Random r= new Random();
        int num=r.nextInt(1,101);
        Scanner sc= new Scanner(System.in);
        while(true){
            System.out.println("请输入你的猜测：");
            int guess=sc.nextInt();
            if(guess>num){
                System.out.println("太大了");
            }
            else if(guess<num){
                System.out.println("太小了");
            }
            else{
                System.out.println("恭喜你，猜对了！");
                break;
            }
        }
    }

    public static void demo3(){
        //猜数字小游戏
        Random r= new Random();
        int num=r.nextInt(1,101);
        Scanner sc= new Scanner(System.in);
        int start=1;
        int end=100;
        while(true){
            System.out.println("请输入你的猜测，范围大致是："+start+","+end);
            int guess=sc.nextInt();
            if(guess>num){
                System.out.println("太大了");
                end=guess-1;
            }
            else if(guess<num){
                System.out.println("太小了");
                start=guess+1;
            }
            else{
                System.out.println("恭喜你，猜对了！");
                break;
            }
        }
    }
}
