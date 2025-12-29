/**
 * This is a student record keeping application, that allows a user
 * to add a student by name and grade, delete, and show current students
 * it also keeps a total
 *
 * @author’s Garland, Kris
 * @assignment CSCI 428 lab 1
 * @date 10/05/2025
 *
 */




package com.example.studentmenufx;

public class Student {

    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;

    }

    public String getName() {
        return this.name;
    }

    public int getGrade() {
        return this.grade;
    }

    @Override
    public String toString() {
        return "Name: " + this.name + ", Grade Level: " + this.grade;

    }





}
