package org.tnsif.cap.c2tc.interfacedemo;

// Marker Interface (empty interface)
interface Registerable {
}

// Student class implementing marker interface
class Student implements Registerable {
    private int id;
    private String name;
    private double fees;
    private String course;

    public Student(int id, String name, double fees, String course) {
        this.id = id;
        this.name = name;
        this.fees = fees;
        this.course = course;
    }
}

public class MarkerInterface {

    public static void main(String[] args) {
        Registerable s = new Student(101, "Neha", 12000, "Java");

        if (s instanceof Registerable) {
            System.out.println("Student is registered for this course");
        } else {
            System.out.println("Student is not registered for this course");
        }
    }
}