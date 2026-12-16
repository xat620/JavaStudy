package cn.circle;

import java.util.Scanner;

public class DeadLoop {
    static void main(String[] args) {
        demo2();
    }

    /*
     * while(true){
     *
     * 循环体；
     *
     * }
     * break: (1)结束switch
     *        （2）结束循环
     *
     * continue：
     *         结束当前循环，继续下一次循环
     *
     * */
    public static void demo1() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入你的年龄：");
            int age = sc.nextInt();
            if (age > 0 && age < 120) {
                System.out.println("年龄输入正确，程序结束！");
                break;
            } else {
                System.out.println("年龄输入错误，请重新输入！");
            }
        }
    }

    public static void demo2() {
        double money = 100000;
        double rate = 0.017;
        double expect = money * 2;
        int count = 0;
        while (true) {
            money = money + money * rate;
            count++;
            if(money>expect){
                break;
            }
            System.out.println("第" + count + "年，现在有" + money);

        }
        System.out.println("第" + count + "年，翻倍，目前有" + money);
    }
}
