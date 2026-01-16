package com.classroom.database;

import com.classroom.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void saveStudent(Student student) {
        String query = "INSERT INTO students (usn, name, branch, semester, room_no) VALUES (?, ?, ?, ?, ?) " +
                       "ON DUPLICATE KEY UPDATE name=?, branch=?, semester=?, room_no=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, student.getUsn());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getBranch());
            stmt.setInt(4, student.getSemester());
            stmt.setString(5, student.getRoomNo());

            // Update part
            stmt.setString(6, student.getName());
            stmt.setString(7, student.getBranch());
            stmt.setInt(8, student.getSemester());
            stmt.setString(9, student.getRoomNo());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void clearAll() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM students");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("usn"),
                    rs.getString("name"),
                    rs.getString("branch"),
                    rs.getInt("semester"),
                    rs.getString("room_no")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
    
    public void updateStudentRoom(String usn, String roomNo) {
        String query = "UPDATE students SET room_no = ? WHERE usn = ?";
         try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, roomNo);
            stmt.setString(2, usn);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
