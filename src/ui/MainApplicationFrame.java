package ui;

import service.StudentService;
import javax.swing.*;
import java.awt.*;

public class MainApplicationFrame extends JFrame {
    private StudentService studentService = new StudentService();

    public MainApplicationFrame() {
        setTitle("Student Attendance Management System - Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(700, 60));
        JLabel headerLabel = new JLabel("Student Attendance Management System");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Menu Panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(7, 1, 5, 5));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        menuPanel.setPreferredSize(new Dimension(200, 500));
        menuPanel.setBackground(new Color(236, 240, 241));

        JButton addBtn = createMenuButton("Add Student");
        JButton viewBtn = createMenuButton("View All Students");
        JButton checkBtn = createMenuButton("Check Short Attendance");
        JButton batchBtn = createMenuButton("View by Batch");
        JButton searchBtn = createMenuButton("Search Student");
        JButton countBtn = createMenuButton("Count Students");
        JButton exitBtn = createMenuButton("Exit");

        menuPanel.add(addBtn);
        menuPanel.add(viewBtn);
        menuPanel.add(checkBtn);
        menuPanel.add(batchBtn);
        menuPanel.add(searchBtn);
        menuPanel.add(countBtn);
        menuPanel.add(exitBtn);

        // Center Panel with welcome message
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("<html><center><h2>Welcome to Student Attendance Management System</h2><br>Select an option from the menu to get started.</center></html>");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        centerPanel.add(welcomeLabel, BorderLayout.CENTER);

        // Layout
        setLayout(new BorderLayout());
        add(headerPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);

        // Initialize database
        studentService.createTable();

        // Event Listeners
        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> viewAllStudents());
        checkBtn.addActionListener(e -> checkAttendance());
        batchBtn.addActionListener(e -> viewByBatch());
        searchBtn.addActionListener(e -> searchStudent());
        countBtn.addActionListener(e -> countStudents());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        return btn;
    }

    private void addStudent() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField fatherField = new JTextField();
        JTextField dobField = new JTextField();
        JTextField batchField = new JTextField();
        JTextField totalField = new JTextField();
        JTextField attendedField = new JTextField();

        Object[] message = {
            "College ID:", idField,
            "Name:", nameField,
            "Father's Name:", fatherField,
            "DOB (YYYY-MM-DD):", dobField,
            "Batch (CA/CB):", batchField,
            "Total Classes:", totalField,
            "Attended Classes:", attendedField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                // Validation
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String fatherName = fatherField.getText().trim();
                String dob = dobField.getText().trim();
                String batch = batchField.getText().trim();
                
                if (id.isEmpty() || name.isEmpty() || fatherName.isEmpty() || 
                    dob.isEmpty() || batch.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "All fields are required!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int total = Integer.parseInt(totalField.getText().trim());
                int attended = Integer.parseInt(attendedField.getText().trim());
                
                if (total < 0 || attended < 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Classes cannot be negative!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (attended > total) {
                    JOptionPane.showMessageDialog(this, 
                        "Attended classes cannot exceed total classes!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                studentService.addStudent(id, name, fatherName, dob, batch, total, attended);
                JOptionPane.showMessageDialog(this, 
                    "Student added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter valid numbers for classes!", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error: " + ex.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void viewAllStudents() {
        JOptionPane.showMessageDialog(this, "Check console for student list.", "View All Students", JOptionPane.INFORMATION_MESSAGE);
        studentService.viewAll();
    }

    private void checkAttendance() {
        JOptionPane.showMessageDialog(this, "Check console for short attendance list.", "Short Attendance", JOptionPane.INFORMATION_MESSAGE);
        studentService.checkAttendance();
    }

    private void viewByBatch() {
        String batch = JOptionPane.showInputDialog(this, "Enter Batch (CA/CB):", "View by Batch", JOptionPane.QUESTION_MESSAGE);
        if (batch != null && !batch.trim().isEmpty()) {
            studentService.viewByBatch(batch);
        }
    }

    private void searchStudent() {
        String id = JOptionPane.showInputDialog(this, "Enter College ID:", "Search Student", JOptionPane.QUESTION_MESSAGE);
        if (id != null && !id.trim().isEmpty()) {
            studentService.searchById(id);
        }
    }

    private void countStudents() {
        studentService.countStudents();
    }
}
