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
public class Exercicio01 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira um numero: ");
        int Num1 = scanner.nextInt();
        
        System.out.print("Insira outro numero: ");
        int Num2 = scanner.nextInt();
        
        if (Num1 > Num2){
            System.out.print("O maior numero e "+Num1);
        }
        else if (Num1 < Num2){
            System.out.print("O maior numero e "+Num2);
        }
        else {
            System.out.print("Os numeros sao iguais");
        }
    }
    
}
