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
public class Exercicio02 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um numero inteiro: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Digite outro numero inteiro: ");
        int num2 = scanner.nextInt();
        
        int soma = num1 + num2;
        
        System.out.print("A soma entre o primeiro e o segundo numero e: "+soma);
    
        scanner.close();
    
    }
  
}
