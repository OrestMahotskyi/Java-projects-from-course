package com.Main;

import com.university.Student;
import com.StudentUtils.StudentUtils;

public class App {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Or");
        s.setAge(18);
        s.setCourse(3);
        s.setEmail("noAtSymbol.com");
        StudentUtils utils = new StudentUtils();
        utils.printWelcomeMessage();
        utils.isEmailValid(s.getEmail());
        utils.printStudentList(new Student[]{s});


        System.out.println(s.getStudentInfo());
        System.out.println(Student.getStudentCount());

    }
}
