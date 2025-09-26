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
public class Exercicio01 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o valor do raio: ");
        double raio = scanner.nextInt();
        
        double area = 3.14159 * raio * raio;
        
        System.out.print("O valor da area e de "+area);
    
    }
  
}
