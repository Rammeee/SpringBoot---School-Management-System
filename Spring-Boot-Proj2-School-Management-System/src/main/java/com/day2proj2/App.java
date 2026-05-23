package com.day2proj2;

import com.day2proj2.models.AdminStaff;
import com.day2proj2.models.Intern;
import com.day2proj2.models.Principal;
import com.day2proj2.models.Teacher;

import com.day2proj2.service.StaffService;
import com.day2proj2.service.StaffServiceImpl;

public class App {

    public static void main(String[] args) {

        StaffService service = new StaffServiceImpl();

        Teacher teacher = new Teacher(
                101,
                "Ravi",
                "Maths",
                40000,
                5000
        );

        AdminStaff admin = new AdminStaff(
                102,
                "Kumar",
                30000,
                5,
                500
        );

        Principal principal = new Principal(
                103,
                "Meena",
                "Science",
                60000,
                7000,
                10000
        );

        Intern intern = new Intern(
                104,
                "Arun",
                12000
        );

        service.addStaff(teacher);
        service.addStaff(admin);
        service.addStaff(principal);
        service.addStaff(intern);

        service.displayAllStaff();

        System.out.println("Total Salary Payout: "
                + service.calculateTotalSalary());
    }
}