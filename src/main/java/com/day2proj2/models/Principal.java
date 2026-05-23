package com.day2proj2.models;

public class Principal extends Teacher {

    private double allowance;

    public Principal(int staffId,
                     String name,
                     String subject,
                     double baseSalary,
                     double incentive,
                     double allowance) {

        super(staffId, name, subject, baseSalary, incentive);

        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {

        return baseSalary + incentive + allowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("Principal");
        System.out.println("ID: " + staffId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}