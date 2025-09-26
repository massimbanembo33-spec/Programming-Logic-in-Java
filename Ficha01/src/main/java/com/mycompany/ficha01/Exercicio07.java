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
public class Exercicio07 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira um numero: ");
        double val1 = scanner.nextDouble();
        
        System.out.print("Insira outro numero: ");
        double val2 = scanner.nextDouble();
        
        double media = (val1 + val2)/2;
        
        System.out.print("A media entre os dois numeros inseridos e "+media);
    }
    
}
