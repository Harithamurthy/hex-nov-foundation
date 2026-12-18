
package com.repository;

import com.dto.CourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public List<CourseDto> getEnrolledCourses(String username) {
        List<CourseDto> list = new ArrayList<>();
        String sql = """
                SELECT
                    c.id AS course_id,
                    c.name AS course_name,
                    c.fee,
                    i.name AS instructor_name,
                    d.name AS department_name
                FROM user u
                JOIN learner l ON l.user_id = u.id
                JOIN learner_course lc ON lc.learner_id = l.id
                JOIN course c ON lc.course_id = c.id
                JOIN instructor i ON c.instructor_id = i.id
                JOIN department d ON c.department_id = d.id
                WHERE u.username = ?
                """;
        try (Connection con = DBConnection.dbconnect();
             PreparedStatement ps = con.prepareStatement(sql)) {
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
            e.printStackTrace();
        }

        return list;
    }

    public int getLearnerId(String username) throws SQLException {
        String sql = """
            SELECT l.id
            FROM learner l
            JOIN user u ON l.user_id = u.id
            WHERE u.username = ?
            """;
        try (Connection con = DBConnection.dbconnect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        }
        return -1;
    }

    public void enrollCourse(int learnerId,int courseId,double amountPaid,String coupon){
        String sql= "{CALL enroll(?,?,?,?)}";
        try(Connection con=DBConnection.dbconnect()){
            CallableStatement cs=con.prepareCall(sql);
            cs.setInt(1,learnerId);
            cs.setInt(2,courseId);
            cs.setDouble(3,amountPaid);
            cs.setString(4,coupon);

            cs.execute();
            IO.println("Enrollment successfull");

        }catch (SQLException e){
            IO.println("Enrollment failed: " + e.getMessage());
        }
    }


    public void updateLearner(String username, String name, String primaryContact,String email, String city, String state, String pincode) {
        String findSql = """
            SELECT l.id, l.contact_id, l.address_id
            FROM learner l
            JOIN user u ON l.user_id = u.id
            WHERE u.username = ?
            """;
        try (Connection con = DBConnection.dbconnect()) {
            con.setAutoCommit(false);
            try {
                int learnerId;
                int contactId;
                int addressId;
                PreparedStatement ps = con.prepareStatement(findSql);
                ps.setString(1, username);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) {
                    IO.println("Learner not found");
                    con.rollback();
                    return;
                }
                learnerId = rs.getInt("id");
                contactId = rs.getInt("contact_id");
                boolean contactNull = rs.wasNull();
                addressId = rs.getInt("address_id");
                boolean addressNull = rs.wasNull();
                rs.close();
                ps.close();
                ps = con.prepareStatement(
                        "UPDATE learner SET name = ? WHERE id = ?");
                ps.setString(1, name);
                ps.setInt(2, learnerId);
                ps.executeUpdate();
                ps.close();
                if (contactNull) {
                    ps = con.prepareStatement("INSERT INTO contact(primary_contact, main_email) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
                    ps.setString(1, primaryContact);
                    ps.setString(2, email);
                    ps.executeUpdate();
                    rs = ps.getGeneratedKeys();
                    rs.next();
                    contactId = rs.getInt(1);
                    rs.close();
                    ps.close();
                    ps = con.prepareStatement("UPDATE learner SET contact_id = ? WHERE id = ?");
                    ps.setInt(1, contactId);
                    ps.setInt(2, learnerId);
                    ps.executeUpdate();
                    ps.close();
                } else {
                    ps = con.prepareStatement(
                            "UPDATE contact SET primary_contact = ?, main_email = ? WHERE id = ?");
                    ps.setString(1, primaryContact);
                    ps.setString(2, email);
                    ps.setInt(3, contactId);
                    ps.executeUpdate();
                    ps.close();
                }
                if (addressNull) {
                    ps = con.prepareStatement("INSERT INTO address(city, state, pincode) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                    ps.setString(1, city);
                    ps.setString(2, state);
                    ps.setString(3, pincode);
                    ps.executeUpdate();
                    rs = ps.getGeneratedKeys();
                    rs.next();
                    addressId = rs.getInt(1);
                    rs.close();
                    ps.close();
                    ps = con.prepareStatement("UPDATE learner SET address_id = ? WHERE id = ?");
                    ps.setInt(1, addressId);
                    ps.setInt(2, learnerId);
                    ps.executeUpdate();
                    ps.close();
                } else {
                    ps = con.prepareStatement("UPDATE address SET city = ?, state = ?, pincode = ? WHERE id = ?");
                    ps.setString(1, city);
                    ps.setString(2, state);
                    ps.setString(3, pincode);
                    ps.setInt(4, addressId);
                    ps.executeUpdate();
                    ps.close();
                }
                con.commit();
                IO.println("Learner profile updated successfully");
            } catch (SQLException e) {
                con.rollback();
                IO.println("Profile update failed: " + e.getMessage());
            }
        } catch (SQLException e) {
            IO.println("Database error: " + e.getMessage());
        }
    }
    public void deleteEnrollment(int learnerId, int courseId){
        String sql = """
            DELETE FROM learner_course
            WHERE learner_id = ? AND course_id = ?
            """;
        try (Connection con = DBConnection.dbconnect()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, learnerId);
            ps.setInt(2, courseId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                IO.println("Course enrollment deleted successfully");
            } else {
                IO.println("Enrollment not found");
            }
        } catch (SQLException e) {
            IO.println("Delete failed: " + e.getMessage());
        }
    }

}
