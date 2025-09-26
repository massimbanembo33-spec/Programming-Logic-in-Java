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
public class Exercicio08 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira um numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Insira outro numero: ");
        int num2 = scanner.nextInt();
        
        if (num1 == num2){
            System.out.print("Os numeros sao iguais!");
        }
        else if (num1 > num2){
            System.out.print("Os numeros sao diferentes, sendo o maior deles "+num1+", e o menor "+num2);
        }
        else {
            System.out.print("Os numeros sao diferentes, sendo o maior deles "+num2+", e o mwnor "+num1);
        }
    }
    
}
