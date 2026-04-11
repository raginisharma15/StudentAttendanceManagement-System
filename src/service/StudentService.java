package service;

import dao.StudentDAO;
import java.sql.*;

public class StudentService {
    private StudentDAO studentDAO = new StudentDAO();

    public void createTable() {
        studentDAO.createTable();
    }

    public void addStudent(String id, String name, String fatherName, String dob, String batch, int total, int attended) {
        if (studentDAO.addStudent(id, name, fatherName, dob, batch, total, attended)) {
            System.out.println("Student added!");
        }
    }

    public void viewAll() {
        ResultSet rs = null;
        try {
            rs = studentDAO.getAllStudents();
            if (rs == null) return;
            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                double pct = (attended * 100.0) / total;
                System.out.printf("%s | %s | %s | %d/%d (%.2f%%)%s\n",
                    rs.getString("college_id"), rs.getString("name"), rs.getString("batch"),
                    attended, total, pct, pct < 75 ? " [Short Attendance]" : "");
            }
        } catch (SQLException e) { 
            System.out.println("Error: " + e.getMessage()); 
        } finally {
            closeResources(rs);
        }
    }

    public void checkAttendance() {
        ResultSet rs = null;
        try {
            rs = studentDAO.getShortAttendanceStudents();
            if (rs == null) return;
            System.out.println("\n--- Short Attendance (<75%) ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                int total = rs.getInt("total_classes"), attended = rs.getInt("attended_classes");
                System.out.printf("%s | %s | %.2f%%\n",
                    rs.getString("college_id"), rs.getString("name"), (attended * 100.0) / total);
            }
            if (!found) System.out.println("All students have >= 75% attendance");
        } catch (SQLException e) { 
            System.out.println("Error: " + e.getMessage()); 
        } finally {
            closeResources(rs);
        }
    }

    public void viewByBatch(String batch) {
        ResultSet rs = null;
        try {
            rs = studentDAO.getStudentsByBatch(batch);
            if (rs == null) return;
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
        } catch (SQLException e) { 
            System.out.println("Error: " + e.getMessage()); 
        } finally {
            closeResources(rs);
        }
    }

    public void searchById(String id) {
        ResultSet rs = null;
        try {
            rs = studentDAO.getStudentById(id);
            if (rs == null) return;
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
        } catch (SQLException e) { 
            System.out.println("Error: " + e.getMessage()); 
        } finally {
            closeResources(rs);
        }
    }

    public void countStudents() {
        int count = studentDAO.countStudents();
        System.out.println("\nTotal Students: " + count);
    }

    private void closeResources(ResultSet rs) {
        try {
            if (rs != null) {
                Statement stmt = rs.getStatement();
                Connection conn = stmt.getConnection();
                rs.close();
                stmt.close();
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Error closing resources: " + e.getMessage());
        }
    }
}
