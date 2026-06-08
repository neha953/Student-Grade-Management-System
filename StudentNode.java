package com.studenttracker;

public class StudentNode {
    Student student;
    StudentNode next;

    public StudentNode(Student student) {
        this.student = student;
        this.next = null;
    }
}