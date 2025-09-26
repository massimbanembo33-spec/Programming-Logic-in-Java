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
public class Exercicio04 {
    public static void main(String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira um numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Insira outro numero: ");
        int num2 = scanner.nextInt();
        
        // Aqui as coisas comecam a ficar doces, kkkk
        int resultado = 0;
        
        //Cuidado com o sinal da condicao "<,>"
        for (int i = 0; i < num2; i++){
        resultado += num1;
        
        }
      System.out.println("Resultado da operacao = "+resultado);
    }
}
