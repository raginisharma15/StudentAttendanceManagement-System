package dao;

import database.DBConnection;
import java.sql.*;

public class StudentDAO {

    public void createTable() {
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                "college_id VARCHAR(50) PRIMARY KEY, name VARCHAR(100), " +
                "father_name VARCHAR(100), dob DATE, " +
                "batch VARCHAR(10), total_classes INT, attended_classes INT)");
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public boolean addStudent(String id, String name, String fatherName, String dob, String batch, int total, int attended) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "INSERT INTO students VALUES (?,?,?,?,?,?,?)")) {
            ps.setString(1, id);  ps.setString(2, name);  ps.setString(3, fatherName);
            ps.setString(4, dob);  ps.setString(5, batch);
            ps.setInt(6, total);  ps.setInt(7, attended);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { 
            System.out.println("Error: " + e.getMessage()); 
            return false;
        }
    }

    public ResultSet getAllStudents() throws SQLException {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return null;
        return conn.createStatement().executeQuery("SELECT * FROM students");
    }

    public ResultSet getShortAttendanceStudents() throws SQLException {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return null;
        return conn.createStatement().executeQuery(
            "SELECT * FROM students WHERE (attended_classes * 100.0 / total_classes) < 75");
    }

    public ResultSet getStudentsByBatch(String batch) throws SQLException {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return null;
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM students WHERE batch = ?");
        ps.setString(1, batch);
        return ps.executeQuery();
    }

    public ResultSet getStudentById(String id) throws SQLException {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return null;
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM students WHERE college_id = ?");
        ps.setString(1, id);
        return ps.executeQuery();
    }

    public int countStudents() {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT COUNT(*) AS total FROM students")) {
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return rs.getInt("total");
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
        return 0;
    }
}
