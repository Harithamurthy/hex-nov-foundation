package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import java.util.stream.Stream;

import java.util.List;
import java.util.Scanner;

public class AdminController {
    Scanner sc=new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1. Onboard instructor");
        IO.println("2. View course info");
        IO.println("3. View learner info");
        IO.println("4. View instructor info");
        IO.println("5. View course info for specific department");
        IO.println("6. View course info with sorting options");
        IO.println("0. Exit");
        IO.println("---------------------------");
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }
    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }
    public List<InstructorDto> getInstructorInfo() {
        return adminDao.getInstructorInfo();
    }
    public void instructorSignUp() {
        IO.println("Enter instructor name:");
        String name = sc.nextLine();
        IO.println("Enter salary:");
        double salary = Double.parseDouble(sc.nextLine());
        IO.println("Enter username:");
        String username = sc.nextLine();
        IO.println("Enter password:");
        String password = sc.nextLine();
        IO.println("Enter phone:");
        String phone = sc.nextLine();
        IO.println("Enter email:");
        String email = sc.nextLine();
        IO.println("Enter city:");
        String city = sc.nextLine();

        adminDao.onboardInstructor(name, salary, username, password, phone, email, city);
        IO.println("Instructor onboarded successfully");
    }
     public List<CourseDto> getCourseInfoByDepartment(){
        return adminDao.getCourseInfoByDepartment();
    }
    public List<CourseDto> getCourseInfoWithSorting(){
        return adminDao.getCourseInfoWithSorting();
    }
}