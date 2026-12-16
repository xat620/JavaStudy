package cn.array;

public class DoubleArrayDemo {
    static void main(String[] args) {

        int[][] arr=new int[][]{
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        System.out.println(arr[1][2]);

        int sum=0;

        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum+=arr[i][j];
            }
        }
        System.out.println("数组内元素的和为：" + sum);
    }


    /*
    二维数组：
    int[][] arr = new int[3][4];
    */


}
