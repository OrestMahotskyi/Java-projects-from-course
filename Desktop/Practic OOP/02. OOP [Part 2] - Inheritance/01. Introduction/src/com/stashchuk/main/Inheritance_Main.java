package com.stashchuk.main;

import com.stashchuk.inheritance.Employee;
import com.stashchuk.inheritance.Student;

public class Inheritance_Main {
    public static void main(String[] args) {
        Student orest = new Student("Orest", 20, "male", 111, "it", 0.0) {};
        System.out.println(orest.getFullName());
        System.out.println(orest.getAge());
        System.out.println(orest.getGender());

        Employee orestM = new Employee("OrestM", 40, "male", "It", "Java engenier", 5000.50, "SoftServe") {};
        System.out.println(orestM.getFullName());
        System.out.println(orestM.getAge());
        System.out.println(orestM.getGender());
    }
}
