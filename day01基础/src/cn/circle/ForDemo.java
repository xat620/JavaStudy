package cn.circle;

/*
for(初始化；boolean表达式；步进语句）{循环体；}
 */
public class ForDemo {
    public static void main(String[] args) {
        demo9();
    }

    public static void demo1() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i++);//0
        }
    }

    public static void demo2() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void demo5() {
        for (int i = 1000; i <= 9999; i++) {
            int a = i % 10;
            int b = i / 10 % 10;
            int c = i / 100 % 10;
            int d = i / 1000 % 10;
            if (a == d && b == c) {
                System.out.println(i);
            }
        }
    }

    public static void demo6() {
        for (int i = 100; i <= 999; i++) {
            int a = i % 10;
            int b = i / 10 % 10;
            int c = i / 100 % 10;
            if (a * a * a + b * b * b + c * c * c == i) {
                System.out.println(i);
            }
        }
    }

    public static void demo7() {
        int count = 0;
        for (int i = 1000; i <= 9999; i++) {
            int a = i % 10;
            int b = i / 10 % 10;
            int c = i / 100 % 10;
            int d = i / 1000 % 10;
            if (a == d && b == c) {
                System.out.print(i + " ");
                count++;
                if (count % 5 == 0) {
                    System.out.println();
                }
            }

        }
    }


    public static void demo8(){
        int count=0;
        for (int i = 100; i <= 999; i++) {
            int a = i % 10;
            int b = i / 10 % 10;
            int c = i / 100 % 10;
            if (a * a * a + b * b * b + c * c * c == i) {
                System.out.print(i+" ");
                count++;
                if(count%2==0){
                    System.out.println();
                }
            }
        }
    }

    public static void demo9(){
        for(int ji=1;ji<=35;ji++){
            int tu=35-ji;
            if(ji*2+tu*4==94){
                System.out.println("鸡有"+ji+"只；"+"兔有"+tu+"只");
            }
        }
    }

}
