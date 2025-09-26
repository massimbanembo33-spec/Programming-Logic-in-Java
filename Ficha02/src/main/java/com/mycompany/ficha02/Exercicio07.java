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
public class Exercicio07 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe a sua nota: ");
        byte n = scanner.nextByte();
        
        if ((n < 0) || (n > 100)){
            System.out.print("Nota Invalida!");
        }
        else if (n <= 49){
            System.out.print("Insuficiente!");
        }
        else if (n <= 64){
            System.out.print("Regular!");
        }
        else if (n <= 84){
            System.out.print("Bom!");
        }
        else {
            System.out.print("Optimo!");
        }
    }
    
}
