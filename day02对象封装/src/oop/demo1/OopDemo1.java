package oop.demo1;

/*
(1)public class 类名{
数据
行为
}
数据：需要记录的，后期才能操作数据，定义变量记录数据
行为：多个步骤，方法是专门存储操作数据的代码的容器，定义方法描述
定义在类中的变量叫成员变量
成员方法少static

创建出对象：
类名 对象名 = new 类名();

对象名.成员变量名=值;

返回值类型 变量名=对象名.方法名（对参数赋值）;

 */

public class OopDemo1 {
    static void main(String[] args) {
        Student stu = new Student();
        stu.name="肖";
        stu.age=22;
        stu.gender="男";


    }
}

class Student{
    String name;
    int age;
    String gender;

    //行为：使用成员方法描述，不用static
    public void study(){}

    public void eat(){}
}