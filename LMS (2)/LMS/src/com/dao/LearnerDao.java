package com.dao;

import com.dto.CourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import com.dto.CourseInstructorStatDto;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    List<CourseDto> getEnrolledCourses(String username);
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();
    int getLearnerId(String username) throws SQLException;
    void enrollCourse(int learnerId,int courseId,double amountPaid,String coupon);
    void updateLearner(String username, String name,String primaryContact, String email,String city, String state, String pincode);
    void deleteEnrollment(int learnerId, int courseId);
}