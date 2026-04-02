/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelregistry;

/**
 *
 * @author meetpanchal
 */
public class Main {
    public static void main(String[] args) {
        HostelRegistry hr = new HostelRegistry();
        hr.addHostel(new Hostel("Royal Care",'B',100,80,true,"Nadiad","916281819"));
        hr.addHostel(new Hostel("Aarav",'G', 130, 90, true, "Vadodara","1991991929"));
        hr.searchHostel("Aarav");
    }

}





1