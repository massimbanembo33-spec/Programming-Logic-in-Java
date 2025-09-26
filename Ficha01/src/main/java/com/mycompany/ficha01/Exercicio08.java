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
public class Exercicio08 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira o primeiro numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Insira o segundo numero: ");
        int num2 = scanner.nextInt();
        
        int temp;
        temp = num1;
        num1 = num2;
        num2 = temp;
        
        System.out.println("O primeiro valor inserido e "+num1);
        System.out.println("O segundo valor inserido e "+num2);
    }
    
}
