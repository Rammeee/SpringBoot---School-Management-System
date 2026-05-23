package com.day2proj2.models;

public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId,
                  String name,
                  double stipend) {

        super(staffId, name);

        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {

        return stipend;
    }

    @Override
    public void displayDetails() {

        System.out.println("Intern");
        System.out.println("ID: " + staffId);
        System.out.println("Name: " + name);
        System.out.println("Stipend: " + stipend);
    }
}