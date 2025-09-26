/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha03;

/**
 *
 * @author simba
 */
public class Exercicio06 {
    public static void main(String[] args ) {
        
        double altura_Chico = 1.50;
        double altura_Ze = 1.10;
        double cres_Chico = 0.2;
        double cres_Ze = 0.3;
        int anos = 0;
        
        while (altura_Chico >= altura_Ze){
            altura_Chico += cres_Chico;
            altura_Ze += cres_Ze;
            anos++;
        }
        System.out.println("Serao necessarios "+anos+" anos");
    }
    
}
