package extendsdemo.demo3;

import java.util.Objects;

public class Zi extends Fu{

    int ziNum=20;

    int fuNum=100;

    public void ziMethod(){
        System.out.println("子类中的功能");
    }

    /*
    override：重写
    super:父类对象，用于访问父类的成员，包括成员变量和成员方法

    toString():返回对象的字符串表示
    equals():比较两个对象是否相等
    hashCode():返回对象的哈希码
     */


    @Override
    public void fuMethod(){
        super.fuMethod();
        System.out.println("子类重写父类的方法");
    }

    @Override
    public String toString() {
        return "Zi{" +
                "ziNum=" + ziNum +
                ", fuNum=" + fuNum +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Zi zi = (Zi) o;
        return ziNum == zi.ziNum && fuNum == zi.fuNum;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ziNum, fuNum);
    }
}
