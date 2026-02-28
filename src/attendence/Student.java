/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package attendence;

/**
 *
 * @author Admin
 */
import java.sql.*;

public class Student extends User {

    // Database credentials (single place)
    private static final String URL = "jdbc:mysql://localhost:3306/empcrud";
    private static final String USER = "root";
    private static final String PASS = "Chaithu@04";

    public Student(String name) {
        super(name);
    }

    // 1️⃣ Mark Attendance
    public void markAttendance(String subject, String status) {
        String sql = "INSERT INTO attendance(name, subject, status, date) VALUES (?, ?, ?, CURDATE())";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, subject);
            pst.setString(3, status);
            pst.executeUpdate();

            System.out.println("Attendance marked for " + name);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ View Attendance
    public void viewAttendance() {
        String sql = "SELECT * FROM attendance WHERE name = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            ResultSet rs = pst.executeQuery();

            System.out.println("ID | Name | Subject | Status | Date");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("subject") + " | " +
                        rs.getString("status") + " | " +
                        rs.getDate("date")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3️⃣ Update Attendance
    public void updateAttendance(int id, String newStatus) {
        String sql = "UPDATE attendance SET status = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, newStatus);
            pst.setInt(2, id);
            pst.executeUpdate();

            System.out.println("Record ID " + id + " updated to " + newStatus);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ Delete Attendance Record
    public void deleteRecord(int id) {
        String sql = "DELETE FROM attendance WHERE id = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

            System.out.println("Record ID " + id + " deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5️⃣ Summary Report (NEW)
    public void generateSummaryReport() {
        String sql = "SELECT status, COUNT(*) AS total FROM attendance WHERE name = ? GROUP BY status";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            ResultSet rs = pst.executeQuery();

            System.out.println("\nAttendance Summary for " + name);
            while (rs.next()) {
                System.out.println(rs.getString("status") + " : " + rs.getInt("total"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}