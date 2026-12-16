package oop.demo2;

public class Person {
    private String name;
    private String skinColor;
    private int age;
    private String gender;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkinColor() {
        return skinColor;
    }

    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        if(age<0 || age>120){
            System.out.println("年龄设置错误");
        }else{
            this.age=age;
        }

    }

    /*
    private:
    特点：权限修饰符的一种，表示私有的，只能在本类中访问

    用set get 方法来访问私有成员变量

    this：特殊的变量，用在成员方法中，或者构造函数中，用来记录正在调用方法的当前对象

    this.age = age;
     */
    public void eat() {
        System.out.println("吃吃吃");
    }
}
