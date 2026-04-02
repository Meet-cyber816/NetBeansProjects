/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.myfirstproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author meetpanchal
 */
public class Myfirstproject {
    
    private static String dbURL = "jdbc:postgresql://localhost:5432/netbeansdb";
    private static String dv = "org.postgresql.Driver";
    private static final String username = "postgres";
    private static String pass = "test";
    
    private static Connection con = null;
    private static Statement st = null;
    private static ResultSet rs = null;
    
    public static void main(String[] args) throws SQLException {
        try {
            Class.forName(dv);
            con = DriverManager.getConnection(dbURL,username,pass);
            st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            ResultSetMetaData metaData = rs.getMetaData();
            int columnIndex = 2;

           // --- Column metadata ---
            String columnName = metaData.getColumnName(columnIndex);
            String columnType = metaData.getColumnTypeName(columnIndex);

            System.out.println("Column Name : " + columnName);
            System.out.println("Column Type : " + columnType);
            System.out.println("Column Values:");

            // --- Column values ---
            while (rs.next()) {
                Object value = rs.getObject(columnIndex);
                 System.out.println(value);
            }

        } catch (ClassNotFoundException ex) {
            System.getLogger(Myfirstproject.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
}
