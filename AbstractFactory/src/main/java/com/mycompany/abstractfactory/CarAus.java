/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractfactory;

/**
 *
 * @author meetpanchal
 */
public class CarAus implements CarAuSpec {

    @Override
    public void createAustraliaEngine() {
      
    }

    @Override
    public void australiaSuspension() {
   
    }

    @Override
    public void australiaChasis() {
     
        
    }

    @Override
    public Car createCar() {
        System.out.println("Australian Car created...");
        return new CarAus();
    }
    
}
