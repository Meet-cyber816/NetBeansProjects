/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hostelregistry;
import java.util.HashMap;
/**
 *
 * @author meetpanchal
 */
public class HostelRegistry {
    HashMap<String, Hostel> hostels = new HashMap<>();
    
    public void addHostel(Hostel h) {
        hostels.put(h.getName(), h);
    }
    public void searchHostel(String key) {
        try{
            var v = hostels.get(key);
            v.showInfo();
        }
        catch(Exception e){
            System.out.println("No Hostel Exists with name "+key);
        }
    }
}
