/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha04;

import java.util.Arrays;

/**
 *
 * @author simba
 */
public class Exercicio01 {
    public static void main (String [] args ){
        
        int [] val = {70, 30, 4, 20, 14, 9, 6};
        
        Arrays.sort(val);
        
        System.out.print("O maior valor de " + val[val.length - 1]);
    }
    
}
