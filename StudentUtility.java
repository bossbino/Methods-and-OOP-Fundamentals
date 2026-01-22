/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentutility;

public class StudentUtility {

    public static void main(String[] args) {

        Student student = new Student();

        student.setDetails("Noveneil Molinas", 20, 85.5);

        System.out.println("Student Name: " + student.getName());
        System.out.println("Passed: " + student.isPassed());
        System.out.println();

        student.displayInfo();
    }
}
