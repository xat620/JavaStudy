package cn.array;

import java.util.Random;

public class Practice2 {
    static void main(String[] args) {
        demo3();
    }

    public static void demo1() {
        double[] arr = {12.9, 53.54, 75.0, 99.1, 3.14};
        double min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(min);
    }

    public static void demo2() {
        int[] arr = new int[10];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(50, 81);
        }
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int ge = num % 10;
            int shi = num / 10 % 10;
            if (ge != 7 && shi != 7) {
                System.out.println(num);
            }
        }
    }

    public static void demo3() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int[] newArr = new int[arr.length];

        int left = 0;
        int right = newArr.length - 1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                newArr[left] = arr[i];
                left++;
            } else {
                newArr[right] = arr[i];
                right--;
            }
        }
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }


}
