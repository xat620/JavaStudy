package staticdemo;

/*
static 静态关键字
在堆的静态区初始化，只会初始化一次
类名.静态成员变量名

静态方法只能访问静态数据或者静态方法
 */

/*
Math:
abs() 绝对值
floor() 向下取整
ceil() 向上取整
round() 四舍五入
pow() 幂，求a的b次幂
 */

/*
Arrays:
toString() 数组转字符串
sort() 排序
 */


public class StaticDemo {

    static void main(String[] args) {
        A.demo();
    }

    public static void demo1() {
        Chinese c1 = new Chinese("xiao", 18);
        Chinese c2 = new Chinese("ao", 22);

        Chinese.nationality = "中国";

        System.out.println(Chinese.nationality);
    }
}
