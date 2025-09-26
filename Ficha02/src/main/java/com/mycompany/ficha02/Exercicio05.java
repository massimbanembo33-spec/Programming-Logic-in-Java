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
public class Exercicio05 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira o primeiro valor: ");
        int val1 = scanner.nextInt();
        
        System.out.print("Insira o segundo valor: ");
        int val2 = scanner.nextInt();
        
        System.out.print("Insira o terceiro valor: ");
        int val3 = scanner.nextInt();
        
        if ((val1 == val2 || val1 == val3 || val2 == val3)){
            System.out.print("Valores invalidos. Os valores inseridos se repetem!");
        }
        else if ((val1 < val2) && (val1 < val3)){
            System.out.print("O menor valor e "+val1);
            }
        else if ((val2 < val1) && (val2 < val3)){
            System.out.print("O menor valor e "+val2);
        }
        else {
            System.out.print("O menor valor e "+val3);
        }
    }
    
}
