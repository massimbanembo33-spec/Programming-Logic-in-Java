/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha03;

/**
 *
 * @author simba
 */
public class Exercicio05 {
    public static void main(String [] args ){
        
        int val1 = 0;
        int val2 = 1;
        int resultado = 0;
        
        System.out.println("A série de Fibonacci é formada pela sequência: ");
        System.out.println(val1+", "+val2);
        
        for (int i = 0; i < 10; i++ ){
            /* Epha, sao maningh cenas
            val1 = 0 && val2 = 1;
            */
        resultado = val1 + val2;
            
        System.out.println(resultado);
        
        val1 = val2;
        val2 = resultado;
        
        }
    
    }

}
