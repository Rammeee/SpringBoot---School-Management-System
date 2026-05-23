package com.day2proj2.service;

import java.util.ArrayList;

import com.day2proj2.models.Staff;

public class StaffServiceImpl implements StaffService {
    // ArrayList to store staff objects
    private ArrayList<Staff> staffList = new ArrayList<>();

    
    @Override
    public void addStaff(Staff staff) {

        staffList.add(staff);
    }

    
    @Override
    public void displayAllStaff() {

        for (Staff staff : staffList) {

            staff.displayDetails();

            System.out.println();
        }
    }

 
    @Override
    public double calculateTotalSalary() {

        double total = 0;

        for (Staff staff : staffList) {

            total += staff.calculateSalary();
        }

        return total;
    }
}
