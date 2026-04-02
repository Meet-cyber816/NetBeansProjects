/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lamda_expressions;

/**
 *
 * @author meetpanchal
 */

@FunctionalInterface
interface Calculator {
    int Calculate(int a, int b);
}

public class Lamda_expressions {
    private static final Calculator add = (a,b) -> a+b;
    private static final Calculator mul = (a,b) -> a*b;
    private static final Calculator sub = (a,b) -> a-b;
    private static final Calculator div = (a,b) -> a/b;
    
    public static void main(String[] args) {
        System.out.println(""+Calculatee(7,9,add));
        System.out.println(""+Calculatee(4,5,mul));
        System.out.println(""+Calculatee(10, 99, sub));
        System.out.println(""+Calculatee(12,0,div));
    }
    public static int Calculatee(int n, int m, Calculator calc) {
        int ans;
        try {
            ans = calc.Calculate(n, m);            
        }
        catch(Exception e) {
            e.getMessage();
            return -1;
        }
        return ans;
    }
}
