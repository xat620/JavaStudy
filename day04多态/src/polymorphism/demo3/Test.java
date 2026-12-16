package polymorphism.demo3;


/*

多态的好处：
绝大部分使用在方法的参数列表中，使用类型接受子类对象，提高方法拓展性
 */


public class Test {

    static void main(String[] args) {

        zha(new Apple());
        zha(new Orange());
    }

    public static void zha(Fruit fruit) {
        fruit.getJuice();
        System.out.println("加糖加盐");
    }

}
