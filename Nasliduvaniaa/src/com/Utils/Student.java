package com.Utils;

public class Student extends Person {
    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public int getAge() {
        return super.getAge();
    }
    @Override
    public String getName() {
        return super.getName();
    }
    public void setName() {
        if(super.getName().length() < 2) {
            System.out.println("Sorry your name is too short");
        }
    }
    public void setAge() {
        if(super.getAge() <17 && super.getAge() > 120) {
            System.out.println("sorry you can't be a student");
        }
    }
    public void printStudent() {
        System.out.println(super.getName() + "- this is a name of student");
        System.out.println(super.getAge() + "- this is a age of student");
    }
}
