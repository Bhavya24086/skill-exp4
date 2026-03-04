package com.skill4.studentdi.model;

public class Student {

    private int id;
    private String name;
    private String dept;
    private int year;

    public Student(int id, String name, String dept, int year) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.year = year;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + dept + " " + year;
    }
}