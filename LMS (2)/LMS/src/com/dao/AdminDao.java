package com.dao;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;

public interface AdminDao {
    List<CourseDto> getCourseInfo();
    List<LearnerDto> getLearnerInfo();
    List<InstructorDto> getInstructorInfo();
    void onboardInstructor(String name,double salary,String username,String password,String phone,String email,String city);
    List<CourseDto> getCourseInfoByDepartment();
    List<CourseDto> getCourseInfoWithSorting();
}