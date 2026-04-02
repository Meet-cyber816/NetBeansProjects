/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.builder;

/**
 *
 * @author meetpanchal
 */
public class Builder {

    public static void main(String[] args) {
        OrderAudi oa = new OrderAudi.AudiBuilder()
                                    .setName("X4")
                                     .setColor("Red")
                      
                                        .setNitro(true)
                                            .build();
                                     oa.Display();
    }
}
