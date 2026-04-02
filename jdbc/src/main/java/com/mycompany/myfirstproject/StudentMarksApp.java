/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myfirstproject;

/**
 *
 * @author meetpanchal
 */
import java.sql.*;

public class StudentMarksApp {

    private static final String DB_URL = "jdbc:derby:studentDB;create=true";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(DB_URL)) {

            // Reusable queries
            String internalQuery =
                    "SELECT student_id FROM student_marks WHERE internal_marks < ?";

            String externalQuery =
                    "SELECT student_id FROM student_marks WHERE external_marks < ?";

            // 1️⃣ Students with internal marks < 16
            System.out.println("Students with internal marks < 16:");
            fetchStudents(con, internalQuery, 16);

            // 2️⃣ Students with external marks < 24
            System.out.println("\nStudents with external marks < 24:");
            fetchStudents(con, externalQuery, 24);

            // 3️⃣ Students with external marks < 18
            System.out.println("\nStudents with external marks < 18:");
            fetchStudents(con, externalQuery, 18);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Reusable method using PreparedStatement
    private static void fetchStudents(Connection con, String sql, int marks)
            throws SQLException {

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, marks);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
            }
        }
    }
}

