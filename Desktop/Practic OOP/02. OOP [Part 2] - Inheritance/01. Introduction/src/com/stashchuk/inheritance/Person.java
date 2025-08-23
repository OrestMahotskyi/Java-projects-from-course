package com.stashchuk.inheritance;

public class Person {
    private String fullName;
    private int age;
    private String gender;

    public String getFullName() {return fullName;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public int getAge() {return age;}
    public void setAge(int age) {
        if(age < 0 && age > 250) {
            System.out.println("Sorry this incorrect");
        } else {
            this.age = age;
        }
    }
    public String getGender() {return gender;}
    public void setGender(String gender) {
        if(gender.equals("female") || gender.equals("male")) {
            this.gender = gender;
        } else {
            System.out.println("Incorrect");
        }
    }
}
