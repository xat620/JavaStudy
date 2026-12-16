package cn.method;

public class MyDemo3 {
    static void main(String[] args) {
        int result=sum2(40,50,60);
        System.out.println(result);
    }
    public static int sum(int a,int b){
        int sum = a + b;
        return sum;
    }
    public static int sum2(int a,int b,int c){
        int sum = a + b + c;
        return sum;
    }
}
