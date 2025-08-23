package com.stashchuk.inheritance;

public class Student extends Person {
    private long id;
    private String degreeProgram;
    private double cgpa;

    public Student() {
        this.id = -1;
        this.degreeProgram = "not-assigned";
        this.cgpa = 0.0;
    }
    public Student(String name, int age, String gender, long id, String degreeProgram, double cgpa) {
        setFullName(name);
        setAge(age);
        setGender(gender);
        this.id = id;
        this.degreeProgram = degreeProgram;
        this.cgpa = cgpa;
    }
}
