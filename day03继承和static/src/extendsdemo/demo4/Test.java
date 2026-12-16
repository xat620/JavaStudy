package extendsdemo.demo4;

public class Test {
    /*
    继承之后，构造函数的特点
    1.子类构造函数第一行有效语句，如果没有显示访问父类的构造，则编译器赠送super（）；访问父类空参构造
    2.子类构造函数第一行有效语句但凡访问其他构造，则编译器不会再赠送super()
    3.如果父类没有无参构造，子类必须手动访问父类有参构造
     */

    static void main(String[] args) {
        Zi zi = new Zi();

    }
}
