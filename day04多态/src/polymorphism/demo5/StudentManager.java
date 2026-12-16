package polymorphism.demo5;

import java.util.Scanner;

public class StudentManager {

    private Student[] students = new Student[100];



    public void showSecondMenu() {
        while (true) {
            System.out.println("----------学生管理系统----------");
            Scanner sc = new Scanner(System.in);
            System.out.println("1.添加学生");
            System.out.println("2.删除学生");
            System.out.println("3.修改学生");
            System.out.println("4.年龄查询学生");
            System.out.println("5.总成绩查询学生");
            System.out.println("6.退出系统");
            System.out.println("7.查询所有学生");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("1.添加学生");
                    addStudent();
                }
                case 2 -> {
                    System.out.println("2.删除学生");
                    deleteStudent();
                }
                case 3 -> {
                    System.out.println("3.修改学生");
                    updateStudent();
                }
                case 4 -> {
                    System.out.println("4.年龄查询学生");
                    findByAge();
                }
                case 5 -> {
                    System.out.println("5.总成绩查询学生");
                }
                case 6 -> {
                    System.out.println("6.退出系统");
                    return;
                }
                case 7 -> {
                    System.out.println("7.查询所有学生");
                    showAllStudent();
                }
            }
        }


    }

    private void addStudent() {
        Scanner sc = new Scanner(System.in);


        System.out.println("请输入学生学号");
        String id = sc.next();
        System.out.println("请输入学生姓名");
        String name = sc.next();
        System.out.println("请输入学生年龄");
        int age = sc.nextInt();
        System.out.println("请输入学生性别");
        String gender = sc.next();
        System.out.println("请输入学生语文成绩");
        int chinese = sc.nextInt();
        System.out.println("请输入学生数学成绩");
        int math = sc.nextInt();
        System.out.println("请输入学生英语成绩");
        int english = sc.nextInt();

        Student stu = new Student(id, name, age, gender, chinese, math, english);

        int index = -1;

        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("学生信息添加失败");
        } else {
            students[index] = stu;
            System.out.println("学生信息添加成功");
        }


    }


    private void deleteStudent() {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生学号");

        String id = sc.next();

        int index = findIndexStudentById(id);

        if (index == -1) {
            System.out.println("无该学生信息！");
        } else {
            students[index] = null;
            System.out.println("学生信息删除成功");
        }


    }

    private void showAllStudent() {
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                System.out.println(students[i]);
            }
        }
    }

    private void updateStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生学号");

        String id = sc.next();

        int index = findIndexStudentById(id);

        if (index == -1) {
            System.out.println("无该学生信息！");
        } else {
            Student oldStudent = students[index];
            System.out.println("请输入新的语文成绩");
            int chinese = sc.nextInt();
            oldStudent.setChinese(chinese);
            System.out.println("学生信息修改成功");

        }


    }

    private void findByAge() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入开始年龄");
        int startAge = sc.nextInt();
        System.out.println("请输入结束年龄");
        int endAge = sc.nextInt();

        int count = 0;
        for (int i = 0; i < students.length; i++) {
            Student stu = students[i];
            if (stu != null) {
                if (stu.getAge() >= startAge && stu.getAge() <= endAge) {
                    System.out.println(stu);
                    count++;
                }
            }
        }

        if (count == 0) {
            System.out.println("无该年龄学生信息！");
        }
    }

    private int findIndexStudentById(String id) {
        for (int i = 0; i < students.length; i++) {
            Student stu = students[i];
            if (stu != null) {
                if (stu.getId().equals(id)) {
                    return i;
                }
            }
        }
        return -1;
    }
}
