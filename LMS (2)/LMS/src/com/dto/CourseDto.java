package com.dto;

public record CourseDto (
        int courseId,
        String courseName,
        double fees,
        String instructorName,
        String departmentName
){ }
