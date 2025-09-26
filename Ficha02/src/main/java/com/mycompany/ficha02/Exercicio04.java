/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha02;

import java.util.Scanner;

/**
 *
 * @author simba
 */
public class Exercicio04 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira o primeiro valor: ");
        int a = scanner.nextInt();
        
        System.out.print("Insira o segundo valor: ");
        int b = scanner.nextInt();
        
        System.out.print("Insira o terceiro valor: ");
        int c = scanner.nextInt();
        
        int soma = a + b;
        
        if (soma == c){
            System.out.print("A soma do primeiro valor e do segundo e igual ao terceiro valor: "+soma);
        }
        else if (soma > c){
            System.out.print("A soma do primeiro valor e do segundo e maior que o terceiro valor: "+soma);
        }
        else {
            System.out.print("A soma do primeiro valor e do segundo e menor que o terceiro valor: "+soma);
        }
    }
    
}
