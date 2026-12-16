package extendsdemo.demo1;

public class Fu {
int fuNum;
private int fuNum1=100;
public void fuMethod() {
    System.out.println("父类方法");
}

    public int getFuNum1() {
        return fuNum1;
    }

    public void setFuNum1(int fuNum1) {
        this.fuNum1 = fuNum1;
    }
}
