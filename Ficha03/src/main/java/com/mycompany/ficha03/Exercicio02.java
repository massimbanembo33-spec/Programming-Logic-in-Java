/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha03;

import java.util.Scanner;

/**
 *
 * @author simba
 */
public class Exercicio02 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);

        int valores;
        int rep = 0;
        int soma_val = 0;
        int quant_val_neg = 0;
        
        while (rep < 5){
            System.out.print("Insira o primeiro numero "+rep+": ");
            valores = scanner.nextInt();
            rep ++;
            
            if (valores > 0){
                soma_val += valores;
            }
            else if (valores < 0){
                quant_val_neg ++;
            }
        }
        
        System.out.println("Dos 50 valores inseridos, a soma dos valores positivos e de "+soma_val);
        System.out.println("E a quantidade dos valores negativos e de: "+quant_val_neg);
    
    }
}
