/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.builder;

/**
 *
 * @author meetpanchal
 */
public class OrderAudi {
    private String name;
    private String color;
    private String wheels;
    private boolean nitro;
    
    private OrderAudi(String m, String c, String w,boolean n) {
          name = m; color=c; wheels=w; nitro = n;
    }
    public void Display() {
        System.out.println("Name: "+name);
        System.out.println("Color: "+color);
        System.out.println("Wheels "+wheels);
        System.out.println("Nitro: "+nitro);
    }
    public static class AudiBuilder {
            private String bname;
            private String bcolor;
            private String bwheels;
            private boolean bnitro;
            
            public AudiBuilder setName(String n) {
                 bname = n;
                 return this;
            }
            public AudiBuilder setColor(String c) {
                 bcolor = c;
                 return this;
            }
            public AudiBuilder setWheels(String w) {
                 bwheels = w;
                 return this;
            }
            public AudiBuilder setNitro(boolean x) {
                 bnitro = x;
                 return this;
            }
            public OrderAudi build() {
                return new OrderAudi(bname,bcolor,bwheels,bnitro);
            }
    }
}
