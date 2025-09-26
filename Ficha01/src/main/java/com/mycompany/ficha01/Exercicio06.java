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
public class Exercicio06 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um numero: ");
        int num = scanner.nextInt();
        
        int quadrado = num * num;
        int cubo = num * num * num;
        
        System.out.println("O quadrado do numero: "+quadrado);
        System.out.println("O cubo do numero: "+cubo);
    }
    
}
