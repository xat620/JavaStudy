package oop.demo3;

public class OopDemo3 {
    static void main(String[] args) {
        Phone p1=new Phone();
        p1.setBrand("HUAWEI");
        p1.setPrice(3999);
        p1.setColor("red");
        p1.setSize(5.5);


        System.out.println(p1.getBrand());
    }
}
