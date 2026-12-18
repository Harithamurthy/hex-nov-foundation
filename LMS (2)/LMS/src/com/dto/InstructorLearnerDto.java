package com.dto;
import java.time.LocalDate;

public record InstructorLearnerDto(
        int learnerId,
        String learnerName,
        String username,
        int courseId,
        String courseName,
        LocalDate dateOfEnroll
) {
}