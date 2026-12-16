package polymorphism.demo4;

/*

弊端：
多态格式下，不能使用子类特有内容，只能使用父类共有的内容

多态的转型：
（1）向上转型
多态格式本身就是一种向上转型的语法
Fu fu = new Zi();
（2）向下转型
子类类型 对象名=（子类类型）父类对象名；
必须是一个还原过程，否则出现ClassCastException

如何避免ClassCastException：
instanceof

对象 instanceof 类型     得到一个布尔值，判断对象是否是该类型



 多态下方法必须重写，因为多态下不能用子类特有功能，只能用父类共有的功能

*/


public class Test {

    static void main(String[] args) {
        Fu fu = new Zi();
        System.out.println(fu.fuNum);
        fu.fuMethod();

        feed(new Zi());
    }


    public static void feed(Fu fu) {
        Zi zi = (Zi) fu;
        zi.ziMethod();
    }
}
