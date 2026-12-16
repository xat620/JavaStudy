package polymorphism.demo2;

/*
     父类类型  对象名 = new 子类类型（）；

     多态本身就是子类乔装成父类的过程

     (1)如果直接访问属性，访问父类中的属性。
     (2)如果访问功能，访问子类的功能。

     栈  main
     堆   new
     方法区  class
 */
public class Test {

    static void main(String[] args) {
        Fu fu = new Zi();

        System.out.println(fu.getNum());

        fu.show();
    }

}
