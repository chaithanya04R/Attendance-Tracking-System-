package attendence;

import java.util.Scanner;

public class Attendence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADMIN LOGIN =====");
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if (!Admin.login(username, password)) {
            System.out.println("❌ Invalid login! Access denied.");
            return;
        }

        System.out.println("✅ Login successful!");

        System.out.print("\nEnter Student Name: ");
        String name = sc.nextLine();
        Student student = new Student(name);

        int choice;

        do {
            System.out.println("\n===== ATTENDANCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Update Attendance");
            System.out.println("4. Delete Attendance Record");
            System.out.println("5. Attendance Summary");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();
                    System.out.print("Enter Status (Present/Absent): ");
                    String status = sc.nextLine();
                    student.markAttendance(subject, status);
                    break;

                case 2:
                    student.viewAttendance();
                    break;

                case 3:
                    System.out.print("Enter Record ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Status: ");
                    String newStatus = sc.nextLine();
                    student.updateAttendance(id, newStatus);
                    break;

                case 4:
                    System.out.print("Enter Record ID: ");
                    int delId = sc.nextInt();
                    student.deleteRecord(delId);
                    break;

                case 5:
                    student.generateSummaryReport();
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}