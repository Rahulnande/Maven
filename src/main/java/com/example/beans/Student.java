package com.example.beans;



public class Student {

    private int id;
    private String name;
    private int rollno;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void display() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(rollno);
    }
}
