/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lamda_expressions;

/**
 *
 * @author meetpanchal
 */
interface Car {
    default void carEngine() {
        System.out.println("This car has a V8 engine!");
    }
}

public class defaultMethod_interface implements Car{
    public static void main(String[] args) {
       defaultMethod_interface di = new defaultMethod_interface();
       di.carEngine();
    }
}
