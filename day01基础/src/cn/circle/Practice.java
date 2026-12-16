package cn.circle;

import java.util.Scanner;

public class Practice {
    static void main(String[] args) {
        //简易计算器
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字：");
        double a = sc.nextDouble();
        System.out.println("请输入第二个数字：");
        double b = sc.nextDouble();
        System.out.println("请输入运算符 +、-、*、/");
        String operate = sc.next();
        /*
        对于String类型来说，==比较的是地址，而不是内容
        应该使用equals方法比较内容
         */
        switch (operate) {
            case "+":
                System.out.println(a + b);
                break;
            case "-":
                System.out.println(a - b);
                break;
            case "*":
                System.out.println(a * b);
                break;
            case "/":
                if (b == 0)
                    System.out.println("除数不能为0");
                else
                    System.out.println(a / b);
                break;
            default:
                System.out.println("请输入正确的运算符！！！");
                break;
        }
    }
}
