package oop.basics;

public class Student {
    String name;
    int age;

    public void display() {
        System.out.println(name + " " + age);
    }
    // constructor
    Student (String name, int age) {
        this.name = name;
        this.age = age;
    }

    // copy constructor
    Student (Student s) {
        this.name = s.name;
        this.age = s.age;
    }

    public static void main (String[] args) {
        Student student = new Student("kartik", 23);
        Student student2 = new Student(student);

        student2.display();

        student.display();
    }
}
