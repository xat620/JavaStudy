package polymorphism.demo5;

public class Teacher extends Person {
    private String id;
    private String salary;
    private String telephone;


    public Teacher() {
    }

    public Teacher(String id, String name, int age, String gender, String salary, String telephone) {
        super(name, age, gender);
        this.id = id;
        this.salary = salary;
        this.telephone = telephone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
