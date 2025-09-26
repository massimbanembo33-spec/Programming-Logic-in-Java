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
public class Exercicio04 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira o primeiro numero: ");
        double a = scanner.nextDouble();
        
        System.out.print("Insira o segundo numero: ");
        double b = scanner.nextDouble();
        
        double c, d;
        
        c = a;
        d = b;
        a = d;
        b = c;
        
        System.out.println("O primeiro numero inserido e "+a);
        System.out.println("O segundo numero inserido e "+b);
    }
    
}
