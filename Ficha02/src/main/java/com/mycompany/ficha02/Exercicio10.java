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
public class Exercicio10 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira un numero: ");
        int num = scanner.nextInt();
        
        if (num % 2 == 0){
            if (num > 0){
                System.out.print("O valor e par e positivo!");
            }
            else if (num < 0){
                System.out.print("O valor e par e negativo!");
            }
            else {
                System.out.print("O valor e par e nulo!");
            }
        }
        else {
            if (num > 0){
                System.out.print("O valor e impar e positivo!");
            }
            else if (num < 0){
                System.out.print("O valor e impar e negativo!");
            }
            else {
                System.out.print("O valor e impar e nulo!");
            }
        }
    }
    
}
