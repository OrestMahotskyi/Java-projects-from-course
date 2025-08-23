package com.stashchuk.main;

import com.stashchuk.classes.Person;
import com.stashchuk.classes.Student;

public class Instanceof_Main {
    public static void main(String[] args) {
        Person orest = new Person("orest", 18);
        System.out.println(orest instanceof Person);
        System.out.println(orest instanceof Student);
        System.out.println(orest instanceof Object);

        Student john = new Student("orest", 18, 111, "deregan2007@gmail.com");
        System.out.println(john instanceof Student);
        System.out.println(john instanceof Person);
        System.out.println(john instanceof Object);
    }
}
