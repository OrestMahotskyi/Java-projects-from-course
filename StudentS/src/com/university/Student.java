package com.university;

public class Student {
    private String name;
    private int age;
    private int course;
    private String email;

    private static int studentCount = 0;

    public Student() {
        this.name = "Orest";
        this.age = 18;
        this.course = 3;
        this.email = "deregan2007@gmail.com";
        studentCount++;
    }
    public Student(String name, int age, int course, String email) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
        studentCount++;

    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public int getCourse() {
        return course;
    }
    public String getEmail() {
        return email;
    }
    public void setName(String name) {
        if(name.length() > 2) {
            this.name = name;
        } else {
            System.out.println("error");
        }
    }
    public void setAge(int age) {
        if(age < 120 && age > 1 ) {
            this.age = age;
        } else if (age < 0) {
            System.out.println("incorrect age");
        }
    }
    public void setCourse(int course) {
        if(course >=1 && course <= 6) {
            this.course = course;
        } else {
            System.out.println("Incorrect");
        }
    }
    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email");
        }
    }
    public String getStudentInfo() {
        return "Name: " + name + ", Age: " + age + ", Course: " + course + ", Email: " + email;
    }

    public void sayHello() {
        System.out.println("Hello " + name);
    }
    public void sayHello(String message) {
        System.out.println(message + name);
    }
    public static int getStudentCount() {
        return studentCount;
    }

}
