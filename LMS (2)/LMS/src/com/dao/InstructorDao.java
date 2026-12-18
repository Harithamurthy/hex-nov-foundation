package com.dao;
import com.dto.CourseDto;
import com.dto.InstructorLearnerDto;

import java.util.List;

public interface InstructorDao {
    List<CourseDto> getMyCourses(String username);
    List<InstructorLearnerDto> getLearnersInMyCourses(String username);
}