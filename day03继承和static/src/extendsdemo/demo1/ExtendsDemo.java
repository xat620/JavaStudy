package extendsdemo.demo1;

public class ExtendsDemo {

    /*
     子类能继承父类中的非私有变量，也能间接继承私有变量
     */

    /*
    public  本类 本包 不同的子类 不同的无关类
    protected 本类 本包 不同的子类
    缺省 本类 本包
    private 本类
     */

    static void main(String[] args) {
        Zi zi=new Zi();
        System.out.println(zi.fuNum);
        zi.fuMethod();
        System.out.println(zi.getFuNum1());
    }
}
