/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha04;

/**
 *
 * @author simba
 */
public class Exercicio03 {
    public static void main (String [] args ){
        
        int [] val = {70, 30, 4, 20, 14, 9, 6};
        
        int soma = 0;
        
        for (int c = 0; c < val.length; c++){
            soma += val[c];
        }
        System.out.println("A soma do vector e "+soma);
    }
    
}
