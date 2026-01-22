/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentutility;

class Student {

    private String name;
    private int age;
    private double grade;

    public void setDetails(String n, int a, double g) {
        name = n;
        age = a;
        grade = g;
    }

    public String getName() {
        return name;
    }

    public boolean isPassed() {
        return grade >= 75;
    }

    public void displayInfo() {
        System.out.println("Student Information\n");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (isPassed() ? "Passed" : "Failed"));
    }
}

