package oop.demo4;

public class Singer {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void sing(){
        System.out.println(name+"正在唱歌");
    }


    public void sing(String name){
        System.out.println(this.name+"正在唱"+name);
    }
}
