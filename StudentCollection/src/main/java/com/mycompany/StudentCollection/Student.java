/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.StudentCollection;
import java.util.Collection;

/**
 *
 * @author meetpanchal
 */
class Student {
    private String s_id;
    private String sname;
    private String mo_no;
    
    public Student(String id,String name, String mo_no) {
        s_id = id; sname = name; this.mo_no = mo_no;
    }
    public String getID() {
        return s_id;
    }
    public String getName() {
        return sname;
    }
    public String getMo_no() {
        return mo_no;
    }
}
