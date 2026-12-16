package oop.demo4;

public class Test {

    static void main(String[] args) {
        Singer s1=new Singer();
        s1.setName("肖");
        Singer s2=new Singer();
        s2.setName("老肖");

        s1.sing();

        s2.sing("小幸运");

    }

}
