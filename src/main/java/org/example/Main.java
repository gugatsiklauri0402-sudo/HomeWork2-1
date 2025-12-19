package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Person person1 = new Person();
        person1.name = "Guga";
        person1.age = 23;

        System.out.println(person1.printInfo() );
        Student student1 = new Student();
        student1.name = "Guga";
        student1.age = 23;

        student1.courseName = "Automation Testing";

        System.out.println(student1.printStudentInfo());

    }
}