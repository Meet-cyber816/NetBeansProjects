/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractfactory;

/**
 *
 * @author meetpanchal
 */
public class CarEurope implements CarEuSpec{

    @Override
    public void createEuropeEngine() {
        System.out.println("Create Engine for Europe...");
    }

    @Override
    public void europeSuspension() {
         System.out.println("Create Suspension for Europe...");
    }

    @Override
    public void europeChasis() {
         System.out.println("Create Chasis for Europe...");
    }

    @Override
    public Car createCar() {
         System.out.println("Europian Car created...");
         return new CarEurope();
    }
    
}
