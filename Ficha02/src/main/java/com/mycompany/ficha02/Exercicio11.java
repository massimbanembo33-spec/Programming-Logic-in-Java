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
public class Exercicio11 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe a sua primeira nota: ");
        float n1 = scanner.nextFloat();
        
        System.out.print("Informe a sua segunda nota: ");
        float n2 = scanner.nextFloat();
        
        System.out.print("Insira a sua terceira nota: ");
        float n3 = scanner.nextFloat();
        
        System.out.println("Escolha uma opcao para o calculo da media!");
        System.out.println("1 - Aritmetrica");
        System.out.println("2 - Ponderada");
        byte op = scanner.nextByte();
        
        if ((op < 1) || (op > 2)){
            
            System.out.print("Opcao Invalida!");
        }
        else if (op == 1){
            
            float media = (n1 + n2 + n3)/3;
            
            System.out.print("A sua media e de "+media+"vl");
        }
        else if (op == 2){
            
            float media = (n1*3 + n2*3 + n3*4)/10;
            
            System.out.print("A sua media e de "+media+"vl");
        }
    }
    
}
