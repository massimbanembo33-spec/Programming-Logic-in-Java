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
public class Exercicio10 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o seu salario bruto: ");
        double SB = scanner.nextDouble();
        
        double DI = SB * 0.1;
        double DF = SB * 0.05;
        double TD = DI + DF;
        double SL = SB - TD;
        
        System.out.print("O seu salario liquido e de "+SL);
    }
    
}
