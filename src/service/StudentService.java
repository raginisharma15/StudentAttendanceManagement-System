package service;

import database.DBConnection;
import java.sql.*;

public class StudentService {

    public void createTable() {
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                "college_id VARCHAR(50) PRIMARY KEY, name VARCHAR(100), " +
                "father_name VARCHAR(100), dob DATE, " +
                "batch VARCHAR(10), total_classes INT, attended_classes INT)");
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void addStudent(String id, String name, String fatherName, String dob, String batch, int total, int attended) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "INSERT INTO students VALUES (?,?,?,?,?,?,?)")) {
            ps.setString(1, id);  ps.setString(2, name);  ps.setString(3, fatherName);
            ps.setString(4, dob);  ps.setString(5, batch);
            ps.setInt(6, total);  ps.setInt(7, attended);
            ps.executeUpdate();
            System.out.println("Student added!");
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void viewAll() {
        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM students")) {
            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                double pct = (attended * 100.0) / total;
                System.out.printf("%s | %s | %s | %d/%d (%.2f%%)%s\n",
                    rs.getString("college_id"), rs.getString("name"), rs.getString("batch"),
                    attended, total, pct, pct < 75 ? " [Short Attendance]" : "");
            }
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void checkAttendance() {
        try (Connection conn = DBConnection.getConnection();
             ResultSet rs = conn.createStatement().executeQuery(
                 "SELECT * FROM students WHERE (attended_classes * 100.0 / total_classes) < 75")) {
            System.out.println("\n--- Short Attendance (<75%) ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                System.out.printf("%s | %s | %.2f%%\n",
                    rs.getString("college_id"), rs.getString("name"), (attended * 100.0) / total);
            }
            if (!found) System.out.println("All students have >= 75% attendance");
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void viewByBatch(String batch) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT * FROM students WHERE batch = ?")) {
            ps.setString(1, batch);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- Students in Batch " + batch + " ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                double pct = (attended * 100.0) / total;
                System.out.printf("%s | %s | %d/%d (%.2f%%)\n",
                    rs.getString("college_id"), rs.getString("name"), attended, total, pct);
            }
            if (!found) System.out.println("No students found in batch " + batch);
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void searchById(String id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT * FROM students WHERE college_id = ?")) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                double pct = (attended * 100.0) / total;
                System.out.println("\n--- Student Found ---");
                System.out.printf("ID: %s | Name: %s | Batch: %s | %d/%d (%.2f%%)\n",
                    rs.getString("college_id"), rs.getString("name"), rs.getString("batch"),
                    attended, total, pct);
            } else {
                System.out.println("No student found with ID: " + id);
            }
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }

    public void countStudents() {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT COUNT(*) AS total FROM students")) {
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                System.out.println("\nTotal Students: " + rs.getInt("total"));
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
