package com.Main;

import com.Utils.Person;
import com.Utils.Student;

public class Main extends Student {
    public Main(String name, int age) {
        super(name, age);
    }

    public static void main(String[] args) {
        Person person = new Person("orest", 18);
        
    }

}
