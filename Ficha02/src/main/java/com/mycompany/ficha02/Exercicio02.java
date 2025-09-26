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
public class Exercicio02 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira um numero: ");
        int N = scanner.nextInt();
        
        if (N <= 10){
            System.out.print("F1");
        }
        else if ((N > 10) && (N <= 100)){
            System.out.print("F2");
        }
        else {
            System.out.print("F3");
        }
    }
    
}
