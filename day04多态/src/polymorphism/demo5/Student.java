package polymorphism.demo5;

public class Student extends Person {
    private String id;
    private int chinese;
    private int math;
    private int english;

    public Student() {
    }

    public Student(String id, String name, int age, String gender, int chinese, int math, int english) {
        super(name, age, gender);
        this.id = id;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getChinese() {
        return chinese;
    }

    public void setChinese(int chinese) {
        this.chinese = chinese;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getEnglish() {
        return english;
    }

    public void setEnglish(int english) {
        this.english = english;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", chinese=" + chinese +
                ", math=" + math +
                ", english=" + english +
                ",name="+ getName()+
                ",age="+ getAge()+
                ",gender="+ getGender()+
                '}';
    }
}
