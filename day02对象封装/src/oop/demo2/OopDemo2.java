package oop.demo2;

public class OopDemo2 {
    static void main(String[] args) {
        Person p = new Person();
        p.setName("张三");
        p.setSkinColor("黄色");
        p.setAge(18);
        p.setGender("男");

        p.eat();

        System.out.println(p.getName());
    }
}
