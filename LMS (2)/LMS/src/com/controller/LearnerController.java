package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc=new Scanner(System.in);
    LearnerDao learnerDao=new LearnerDaoImpl();
    public void process(String username){
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1. See all enrolled courses");
            IO.println("2. Enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor Stat");
            IO.println("5. Update Learner Profile");
            IO.println("6. Delete Course Enrollment");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;
            switch(input){
                case 1 -> {
                    List<CourseDto> list = learnerDao.getEnrolledCourses(username);
                    if (list.isEmpty()) {
                        IO.println("No enrolled courses");
                    } else {
                        for (CourseDto course : list) {
                            System.out.println(course);
                        }
                    }
                }
                case 2->{
                    try {
                        int learnerId = learnerDao.getLearnerId(username);
                        if (learnerId == -1) {
                            System.out.println("Learner not found!");
                            break;
                        }
                        System.out.println("Enter Course ID:");
                        int courseId = sc.nextInt();
                        System.out.println("Enter Amount Paid:");
                        double amountPaid = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter Coupon (if any):");
                        String coupon = sc.nextLine();
                        learnerDao.enrollCourse(learnerId, courseId, amountPaid, coupon);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                case 4->{
                    List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                }
                case 5->{
                    System.out.println("Enter your name:");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.println("Enter primary contact:");
                    String primaryContact = sc.nextLine();
                    System.out.println("Enter email:");
                    String email = sc.nextLine();
                    System.out.println("Enter city:");
                    String city = sc.nextLine();
                    System.out.println("Enter state:");
                    String state = sc.nextLine();
                    System.out.println("Enter pincode:");
                    String pincode = sc.nextLine();
                    learnerDao.updateLearner(username,name,primaryContact,email,city,state,pincode);
                }
                case 6 -> {
                    try {
                        int learnerId = learnerDao.getLearnerId(username);
                        if (learnerId == -1) {
                            IO.println("Learner not found");
                            break;
                        }
                        IO.println("Enter Course ID to delete enrollment:");
                        int courseId = sc.nextInt();
                        learnerDao.deleteEnrollment(learnerId, courseId);
                    } catch (SQLException e) {
                        IO.println("Error: " + e.getMessage());
                    }
                }
                default->{IO.println("Invalid input");}
            }
        }


    }
}