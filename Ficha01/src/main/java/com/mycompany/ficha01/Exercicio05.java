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
public class Exercicio05 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o valor do comprimento: ");
        double comprimento = scanner.nextDouble();
        
        System.out.print("Informe o valor da largura: ");
        double largura = scanner.nextDouble();
        
        System.out .print("Informe o valor da altura: ");
        double altura = scanner.nextDouble();
        
        double volume = comprimento * largura * altura;
        
        System.out.print("O valor do volume e "+volume);
                
    }
}
