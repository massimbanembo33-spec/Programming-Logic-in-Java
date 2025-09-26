/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha01;

import java.util.Scanner;

/**
 *
 * @author simba
 */
public class Exemplo09 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe a velocidade do veiculo em Km/h: ");
        double Km_h = scanner.nextDouble();
        
        double M_s = Km_h * 3.6;
        
        System.out.print("A velocidade do veiculo em m/s e de: "+M_s);
                
    }
    
}
