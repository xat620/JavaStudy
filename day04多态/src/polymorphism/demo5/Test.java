package polymorphism.demo5;

/*
学生管理系统和老师管理系统
 */

import java.util.Scanner;

public class Test {

    static void main(String[] args) {

        StudentManager sm=new StudentManager();

        while (true) {
            System.out.println("----------武汉理工大学----------");
            System.out.println("请输入你的选择");

            Scanner sc = new Scanner(System.in);

            System.out.println("1.学生管理系统");
            System.out.println("2.老师管理系统");
            System.out.println("3.退出系统");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sm.showSecondMenu();
                }
                case 2 -> {
                    System.out.println("进入老师管理系统");
                }
                case 3 -> {
                    System.out.println("退出系统");
                    return;
                    //return;
                    //break no;
                    //System.exit(0);
                }
            }
        }


    }


}
