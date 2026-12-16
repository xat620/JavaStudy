package cn.array;

public class ParamQuestion {

    static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        demo1(arr);
        System.out.println(arr[2]);
    }

    public static void demo1(int[] arr) {
        arr[2] = 100;
    }
/*
与局部、全局变量不同的是，new产生的数组存在堆中，在方法中改变也会影响堆中的数据
 */

}
