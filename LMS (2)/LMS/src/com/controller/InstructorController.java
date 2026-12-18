package com.controller;
import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorLearnerDto;

import java.util.List;
import java.util.Scanner;

public class InstructorController {
    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();
    public void process(String username) {
        while (true) {
            IO.println("----------Instructor Dashboard----------");
            IO.println("1. View My Courses");
            IO.println("2. View Learners Enrolled in My Courses");
            IO.println("0. Exit");
            IO.println("----------------------------------------");
            int input = sc.nextInt();
            if (input == 0) {
                break;
            }
            switch (input) {
                case 1 -> {
                    List<CourseDto> list = instructorDao.getMyCourses(username);
                    if (list.isEmpty()) {
                        IO.println("No courses assigned to you");
                    } else {
                        list.forEach(System.out::println);
                    }
                }
                case 2 -> {
                    List<InstructorLearnerDto> list =
                            instructorDao.getLearnersInMyCourses(username);
                    if (list.isEmpty()) {
                        IO.println("No learners enrolled in your courses");
                    } else {
                        list.forEach(System.out::println);
                    }
                }
                default -> IO.println("Invalid input");
            }
        }
    }
}