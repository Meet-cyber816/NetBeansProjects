/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com;
import java.sql.*;
/**
 *
 * @author meetpanchal
 */
public class Jdbc {
    private static String dbusername = "postgres";
    private static String dbpassword = "test";
    private static String tname = "myapp1";
    private static String dbUrl = "jdbc:postgresql://localhost:5432/netbeansdb";
    private static Connection con = null;
    
    private static void initDb() {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(dbUrl, dbusername, dbpassword);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public static boolean validateUser(String user, String pass) {
        try {
            if ( con == null) {
                initDb();
            }
            PreparedStatement ps = con.prepareStatement("SELECT 1 FROM " + tname + " WHERE USERNAME=? AND PASSWORD=?");
            ps.setString(1, user);
            ps.setString(2, pass);
            
            ResultSet rs = ps.executeQuery();
            if ( rs.next() ) return true;
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
}
