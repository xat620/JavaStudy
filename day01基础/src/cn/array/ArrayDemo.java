package cn.array;

import java.util.Random;

public class ArrayDemo {
    static void main(String[] args) {
//        静态初始化数组：
//        int[] arr5;
//        arr5=new int[]{5,6,9};
//        int[] arr=new int[]{1,5,9,18,28,37};
//        double[] arr1=new double[]{1.2,1.5,1.7};
//        String[] arr3=new String[]{"肖","xiao","tian"};
        demo8();
    }

    public static void demo1() {
        int[] arr = {1, 2, 3};
        arr[1] = 256;
        System.out.println(arr[1]);
    }

    //遍历数组
    //数组名.length  ->  数组长度
    public static void demo2() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("数组内元素的和为：" + sum);
    }

    public static void demo3() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                sum += arr[i];
            }
        }
        System.out.println("数组内奇数的和为：" + sum);
    }

    public static void demo4() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("数组内的最大值为：" + max);
    }

    public static void demo5() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int max = arr[0];
        int flag = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                flag = i;
            }
        }
        System.out.println("数组内最大值的下标是：" + flag);
    }

    public static void demo6() {
        //反转数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int leftIndex = 0;
        int rightIndex = arr.length - 1;
        while (true) {
            int temp = arr[leftIndex];
            arr[leftIndex] = arr[rightIndex];
            arr[rightIndex] = temp;
            leftIndex++;
            rightIndex--;
            if (leftIndex >= rightIndex) {
                break;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }

    public static void demo7(){
        //动态初始化数组
        //数据类型[] 数组名= new 数据类型[长度];
        int[] arr=new int[10];

        Random r= new Random();
        for(int i=0;i<arr.length;i++){
            arr[i]=r.nextInt(1,101);
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        /*
        java的jvm中内存划分
        虚拟机栈：给正在运行的java方法开辟独立的栈帧，存放局部变量，方法调用痕迹，其它缓存
        堆：存new出来的产物，凡是在堆中申请的空间都自带默认值，整数：0；小数：0.0，boolean：false，char：'\u0000'，其他均为null
        方法区：存储.java文件翻译成.class文件内存中的东西
        本地方法区：用来为本地方法（不是java写的，其他语言的）开辟栈帧，存储本地方法内部的变量等相关的区域
        程序计数器（寄存器）：用来缓存和cpu交互的数据
         */

        /*
        javac ArrayDemo.java ---> ArrayDemo.class
        java ArrayDemo
        类加载器将.class文件加载到方法区以字节码对象的形式存储
        jvm自动调用该字节码对象的main主函数
        我们java方法一旦被调用就会在栈内存中开辟独立的栈帧
         */
    }

    public static void demo8(){
        int[] arr1={1,2,3};
        int[] arr2=arr1;

        arr2[1]=100;
        System.out.println(arr1[1]);
    }


}
