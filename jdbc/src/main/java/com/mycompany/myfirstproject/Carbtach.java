/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myfirstproject;
import java.sql.*;
import java.util.Scanner;
/**
 *
 * @author meetpanchal
 */
public class Carbtach {
    private static Scanner sc = new Scanner(System.in);
    private static final String driver = "org.postgresql.Driver";
    private static final String dbURL = "jdbc:postgresql://localhost:5432/netbeansdb";
    private static final String username = "postgres";
    private static final String pass = "test";
    private static final String table_name = "car";
    
    private static Connection con = null;
    private static PreparedStatement ps = null;
     
    public static void main(String[] args) {
        try
        {
        
        Class.forName(driver);
        con = DriverManager.getConnection(dbURL,username,pass);
        
        con.setAutoCommit(false);
        con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
        
        Object input;
        ps = con.prepareStatement("INSERT INTO "+table_name+" VALUES (?,?,?)");
        for (int i=0;i<3;i++) {
            System.out.print("Enter car id: ");
            input = sc.nextInt();
            sc.nextLine();
            ps.setInt(1, (int)input);
            
            System.out.print("Enter car name: ");
            input = sc.nextLine();
            ps.setString(2, input.toString());
            
            System.out.print("Enter price: ");
            input = sc.nextFloat();
            sc.nextLine();
            ps.setFloat(3, (float)input);
            
            ps.addBatch();
        }
        
        ps.executeBatch();
        con.commit();
        System.out.println("Commited succefully!!!");
        
        }
        catch(Exception e ) {
            try{con.rollback();}
            catch (Exception a){
                a.printStackTrace();
            }
        }
        finally {
            try{    
                ps.close();
                con.close();
            }
            catch(Exception w){}
        }
        
    }
}
