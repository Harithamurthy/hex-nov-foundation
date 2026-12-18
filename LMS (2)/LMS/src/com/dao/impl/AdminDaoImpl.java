package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Course;
import com.model.Instructor;
import com.repository.AdminRepository;

import java.util.List;
import java.util.Scanner;
import java.util.Comparator;
import com.utility.CourseSortUtility;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();
    Scanner sc=new Scanner(System.in);
    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }
    @Override
    public List<LearnerDto> getLearnerInfo() {
        return adminRepository.getLearnerInfo();
    }
    @Override
    public List<InstructorDto> getInstructorInfo() {
        return adminRepository.getInstructorInfo();
    }
    @Override
    public void onboardInstructor(String name, double salary, String username,
                                  String password, String phone, String email,
                                  String city) {
        adminRepository.onboardInstructor(name, salary, username, password, phone, email, city);
    }
    public List<CourseDto> getCourseInfoByDepartment(){
        List<CourseDto> list=adminRepository.getCourseInfo();//to get courses

        List<String> listdept=list.stream().map(c->c.departmentName()).distinct().toList();
        int c=1;
        for(String dept:listdept){
            IO.println("Press "+ c++ +" for "+dept);
        }
        int input=sc.nextInt();
        if(input<1||input>listdept.size()){
            IO.print("Invalid Department!");
            return List.of();
        }
        List<CourseDto> filteredlist=list.stream().filter(dto->dto.departmentName().equals(listdept.get(input-1))).toList();
        return filteredlist;
    }
    public List<CourseDto> getCourseInfoWithSorting(){
        List<CourseDto>list=adminRepository.getCourseInfo();
        IO.println("1. Sorting by fee ASC");
        IO.println("2. Sorting by fee DESC");
        IO.println("3. Sorting by natural order of Id");
        IO.println("4. Sorting by course name");
        int input=sc.nextInt();
        switch(input){
            case 1->{
                IO.println("-----------All Courses sorted by fee ASC order---------");
                return list.stream().
                       sorted(new CourseSortUtility()).// .sorted((CourseDto c1, CourseDto c2) -> (int)(c1.fee() - c2.fee())) // here the compare logic of fee in ASC order must go
                       toList();
            }
            case 2->{
                return list.stream().sorted((CourseDto c1,CourseDto c2)->{
                    return (int)(c2.fees()-c1.fees());// here the compare logic of fee in DESC order must go
                }).toList();
            }
            case 3->{
                return list.stream().sorted(Comparator.comparing(CourseDto::courseId)) //natural order by courseId
                        .toList();
            }
            case 4->{
                return list.stream().sorted((CourseDto c1,CourseDto c2)->
                    c1.courseName().compareToIgnoreCase(c2.courseName())).
                        toList();
            }
            default -> {
                IO.println("Invalid input");
                return List.of();
            }
        }
    }
}