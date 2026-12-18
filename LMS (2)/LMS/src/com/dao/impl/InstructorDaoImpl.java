package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.dto.InstructorLearnerDto;
import com.repository.InstructorRepository;
import java.util.List;

public class InstructorDaoImpl implements InstructorDao {
    InstructorRepository instructorRepository = new InstructorRepository();

    public List<InstructorLearnerDto> getLearnersInMyCourses(String username) {
        return instructorRepository.getLearnersInMyCourses(username);
    }
    public List<CourseDto> getMyCourses(String username) {
        return instructorRepository.getMyCourses(username);
    }
}