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

public class Admin {

    private static final String URL = "jdbc:mysql://localhost:3306/empcrud";
    private static final String USER = "root";   // or root
    private static final String PASS = "Chaithu@04";     // your DB password

    public static boolean login(String username, String password) {

        String sql = "SELECT * FROM admin WHERE username=? AND password=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            return rs.next(); // true if login success

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}