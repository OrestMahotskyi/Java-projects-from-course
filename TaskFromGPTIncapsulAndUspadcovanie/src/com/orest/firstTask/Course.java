package com.orest.firstTask;

public class Course {
    private String name;
    private int duration;
    private String level;

    public Course() {
        name = "none";
        duration = 80;
        level = "Beginner";
    }
    public Course(String name, String level) {
        this.name = name;
        this.level = level;
        duration = 80;
    }

    public String getName() {return name;}
    public int getDuration() {return duration;}
    public String getLevel() {return level;}

    public void setName(String name) {
        if(name.length() > 0) {
            System.out.println("My congratulation you our student");
            this.name = name;
        } else {
            System.out.println("Sorry you can't be out student");
        }
    }
    public void setDuration(int duration) {
        if(duration < 0) {
            System.out.println("Error");
        } else{
            this.duration = duration;
        }
    }
    public void setLevel(String level ) {
        if(level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Sorry it's wrong");
        }
    }
    public void printInfo() {
        System.out.println("Course: Java the name is:" + name + " the duration of lecture: "+ duration + " the level of program: " + level );
    }

    public static void main(String[] args) {
        Course course1 = new Course();
        Course course2 = new Course("None", "Beginner");
        course1.printInfo();
        course2.printInfo();
    }
}
