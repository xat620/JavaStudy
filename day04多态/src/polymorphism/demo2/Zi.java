package polymorphism.demo2;

import java.awt.*;

public class Zi extends Fu{
    private int num=10;

    @Override
    public int getNum() {
        return num;
    }

    @Override
    public void setNum(int num) {
        this.num = num;
    }

    public void show(){
        System.out.println("子类方法");
    }
}

