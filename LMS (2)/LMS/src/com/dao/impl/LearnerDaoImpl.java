package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository=new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        // group by using streams
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }
    public List<CourseDto> getEnrolledCourses(String username) {
        return learnerRepository.getEnrolledCourses(username);
    }
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() { // group by using SQL
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }
    public int getLearnerId(String username) throws SQLException {
        return learnerRepository.getLearnerId(username);
    }
    public void enrollCourse(int learnerId,int courseId,double amountPaid,String coupon){
         learnerRepository.enrollCourse(learnerId,courseId,amountPaid,coupon);
    }
    public void updateLearner(String username, String name,String primaryContact, String email,String city, String state, String pincode){
        learnerRepository.updateLearner(username,name,primaryContact,email,city,state,pincode);
    }

    public void deleteEnrollment(int learnerId, int courseId) {
        learnerRepository.deleteEnrollment(learnerId, courseId);
    }
}