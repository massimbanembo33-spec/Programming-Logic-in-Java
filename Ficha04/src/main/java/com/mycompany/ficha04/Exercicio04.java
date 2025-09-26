/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha04;

/**
 *
 * @author simba
 */
public class Exercicio04 {
    
    static int Factorial (int num){
        int resultado = 1;
            for (int c = num; c >= 1; c--){
                resultado *= c;
        }
            return resultado;
    }
    
    public static void main (String [] args){
        int resultado = Factorial(5);
        
        System.out.print(resultado);
    }
}
