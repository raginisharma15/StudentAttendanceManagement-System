import service.StudentService;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static StudentService studentService = new StudentService();

    public static void main(String[] args) {
        studentService.createTable();
        int choice;
        do {
            System.out.println("\n=== Student Attendance Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Check Short Attendance");
            System.out.println("4. View Students by Batch");
            System.out.println("5. Search Student by College ID");
            System.out.println("6. Count Total Students");
            System.out.println("7. Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());
            if      (choice == 1) addStudent();
            else if (choice == 2) studentService.viewAll();
            else if (choice == 3) studentService.checkAttendance();
            else if (choice == 4) viewByBatch();
            else if (choice == 5) searchById();
            else if (choice == 6) studentService.countStudents();
        } while (choice != 7);
        sc.close();
    }

    static void addStudent() {
        System.out.print("College ID: ");       String id         = sc.nextLine();
        System.out.print("Name: ");             String name       = sc.nextLine();
        System.out.print("Father's Name: ");    String fatherName = sc.nextLine();
        System.out.print("DOB (YYYY-MM-DD): "); String dob        = sc.nextLine();
        System.out.print("Batch (CA/CB): ");    String batch      = sc.nextLine();
        System.out.print("Total Classes: ");    int total         = Integer.parseInt(sc.nextLine());
        System.out.print("Attended Classes: "); int attended      = Integer.parseInt(sc.nextLine());
        
        studentService.addStudent(id, name, fatherName, dob, batch, total, attended);
    }

    static void viewByBatch() {
        System.out.print("Enter Batch (CA/CB): ");
        String batch = sc.nextLine();
        studentService.viewByBatch(batch);
    }

    static void searchById() {
        System.out.print("Enter College ID: ");
        String id = sc.nextLine();
        studentService.searchById(id);
    }
}
