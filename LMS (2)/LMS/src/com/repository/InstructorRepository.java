package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorLearnerDto;
import com.utility.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {
    public List<CourseDto> getMyCourses(String username) {
        List<CourseDto> list = new ArrayList<>();
        String sql = """
                SELECT
                    c.id AS course_id,
                    c.name AS course_name,
                    c.fee,
                    i.name AS instructor_name,
                    d.name AS department_name
                FROM instructor i
                JOIN user u ON i.user_id = u.id
                JOIN course c ON c.instructor_id = i.id
                JOIN department d ON c.department_id = d.id
                WHERE u.username = ?
                """;
        try (Connection con = DBConnection.dbconnect()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CourseDto dto = new CourseDto(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDouble("fee"),
                        rs.getString("instructor_name"),
                        rs.getString("department_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Error fetching courses: " + e.getMessage());
        }
        return list;
    }
    public List<InstructorLearnerDto> getLearnersInMyCourses(String username) {
        List<InstructorLearnerDto> list = new ArrayList<>();
        String sql = """
            SELECT
                l.id AS learner_id,
                l.name AS learner_name,
                u.username,
                c.id AS course_id,
                c.name AS course_name,
                lc.date_of_enroll
            FROM instructor i
            JOIN user iu ON i.user_id = iu.id
            JOIN course c ON c.instructor_id = i.id
            JOIN learner_course lc ON lc.course_id = c.id
            JOIN learner l ON lc.learner_id = l.id
            JOIN user u ON l.user_id = u.id
            WHERE iu.username = ?
            """;
        try (Connection con = DBConnection.dbconnect()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                InstructorLearnerDto dto = new InstructorLearnerDto(
                        rs.getInt("learner_id"),
                        rs.getString("learner_name"),
                        rs.getString("username"),
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDate("date_of_enroll").toLocalDate()
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Error fetching learners: " + e.getMessage());
        }
        return list;
    }
}