package dao;

import config.DBConnection;
import models.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public boolean addEnrollment(Enrollment enrollment) {

        try {
            Connection conn = DBConnection.getConnection();

            String check = "SELECT * FROM enrollment WHERE student_id=? AND course_id=?";
            PreparedStatement checkStatement = conn.prepareStatement(check);

            checkStatement.setInt(1, enrollment.getStudentId());
            checkStatement.setInt(2, enrollment.getCourseId());

            ResultSet rs = checkStatement.executeQuery();

            if (rs.next()) {
                return false;
            }

            String sql = "INSERT INTO enrollment VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, enrollment.getStudentId());
            ps.setInt(2, enrollment.getCourseId());
            ps.setDate(3, Date.valueOf(enrollment.getEnrollmentDate()));

            ps.executeUpdate();

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean updateEnrollment(Enrollment enrollment) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE enrollment SET enrollment_date=? WHERE student_id=? AND course_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(enrollment.getEnrollmentDate()));
            ps.setInt(2, enrollment.getStudentId());
            ps.setInt(3, enrollment.getCourseId());

            ps.executeUpdate();

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public boolean deleteEnrollment(int studentId, int courseId) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM enrollment WHERE student_id=? AND course_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ps.executeUpdate();

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public List<Enrollment> getAllEnrollments() {

        List<Enrollment> enrollments = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM enrollment";

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Enrollment enrollment = new Enrollment(
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getDate("enrollment_date").toLocalDate()
                );

                enrollments.add(enrollment);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return enrollments;
    }
}
