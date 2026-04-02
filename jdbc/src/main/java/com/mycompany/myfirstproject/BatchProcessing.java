/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myfirstproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author meetpanchal
 */
public class BatchProcessing {
     
    private static String dbURL = "jdbc:postgresql://localhost:5432/netbeansdb";
    private static String dv = "org.postgresql.Driver";
    private static final String username = "postgres";
    private static String pass = "test";
    
    private static Connection con = null;
    private static PreparedStatement pst = null;
    private static ResultSet rs = null;
    
    public static void main(String[] args) throws SQLException {
        try {
            Class.forName(dv);
            con = DriverManager.getConnection(dbURL,username,pass);
            
            con.setAutoCommit(false);  
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            Scanner sc = new Scanner(System.in);
            String id = new String(), name = new String(), address = new String();
            pst = con.prepareStatement("INSERT INTO student VALUES (?,?,?)");
           for (int i=0;i<3;i++){
              
               System.out.println("Enter id: ");
               id = sc.next();
               sc.nextLine();
               
               System.out.println("Enter name: ");
               name = sc.nextLine();
            
               
               System.out.println("Enter address: ");
               address= sc.nextLine();
              
               pst.setString(1, id);
               pst.setString(2, name);
               pst.setString(3, address);
               pst.addBatch();
           }    
           
           pst.executeBatch();
            
           con.commit();
           System.out.println("Transaction committed with batch processing");
        }
        catch(Exception e){
            try{
                con.rollback();
                System.out.println("Transaction rolled back");
            }
            catch( SQLException se){
                se.printStackTrace();
            }   
            finally {
                try {
                   if (pst != null) pst.close();
                   if (pst != null) pst.close();
                   if (con != null) {
                        con.setAutoCommit(true); // restore
                        con.close();
                   }
                }   
                catch (SQLException es) {
                    es.printStackTrace();
                }
            } 
        }
        
    }    
}
