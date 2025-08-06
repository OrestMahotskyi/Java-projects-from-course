package com.StudentUtils;

import com.university.Student;

public class StudentUtils {
    public void printWelcomeMessage() {
        System.out.println("Welcome to Student Management System");
    }
    public void isEmailValid(String email) {
        boolean containsAt = email.contains("@");
        if (containsAt) {
            System.out.println("The string contains the '@' character.");
        } else {
            System.out.println("The string does not contain the '@' character.");
        }
    }
    public void printStudentList(Student[] students) {
        for (Student s : students) {
            System.out.println(s.getStudentInfo());
        }
    }
}
