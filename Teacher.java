package com.First;

public class Teacher {
    String teacherId;
    String name;
    String password;

    Teacher(String teacherId, String name, String password) {
        this.teacherId = teacherId;
        this.name = name;
        this.password = password;
    }

    void display() {
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Teacher Name: " + name);
    }
}
