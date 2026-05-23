package com.day2proj2.service;

import com.day2proj2.models.Staff;

public interface StaffService {

    void addStaff(Staff staff);

    void displayAllStaff();

    double calculateTotalSalary();
}