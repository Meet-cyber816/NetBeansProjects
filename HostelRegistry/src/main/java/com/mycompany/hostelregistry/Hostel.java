/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelregistry;

/**
 *
 * @author meetpanchal
 */
public class Hostel {
    String name;
    char gender;
    int total_rooms;
    int ac_rooms;
    int non_ac_rooms;
    boolean food_facility;
    String address;
    String contact;
    
    public String getName(){
        return name;
    }
    
    public Hostel(String n, char g, int t, int a, boolean ff, String add, String c){
        name =n; gender = g; total_rooms = t; ac_rooms = a;
        non_ac_rooms = t-a;
        food_facility = ff;
        address=add;
        contact = c;
    }
    
    public void showInfo(){
        System.out.println("Gender: "+gender+", Total Rooms: "+total_rooms+", Ac Rooms: "+ac_rooms+", Non-Ac rooms: "+non_ac_rooms+
        ", Food facility: "+food_facility+", Address: "+address+", Contact: "+contact);
    }
}
