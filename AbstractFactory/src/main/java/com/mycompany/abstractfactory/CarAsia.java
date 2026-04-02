/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractfactory;

/**
 *
 * @author meetpanchal
 */
public class CarAsia implements CarAsiaSpec {

    @Override
    public void createAsiaEngine() {
        System.out.println("Create Engine for Asia...");
    }

    @Override
    public void aisaSuspension() {
        System.out.println("Create Suspension for Asia...");
    }

    @Override
    public void asiaChasis() {
        System.out.println("Create Chasis for Asia...");
    }

    @Override
    public Car createCar() {
        System.out.println("Asian Car created");
        return new CarAsia();
    }
    
}
