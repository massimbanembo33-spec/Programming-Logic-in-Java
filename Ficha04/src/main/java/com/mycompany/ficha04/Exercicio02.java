/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ficha04;

import java.util.Scanner;

/**
 *
 * @author simba
 */
public class Exercicio02 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        int [] val = {70, 30, 4, 20, 14, 9, 6};
        
        System.out.print("Insira um valor para verificacao: ");
        int num = scanner.nextInt();
        
        for (int c = 0; c < val.length; c++){
            if (num == val[c]){
                System.out.println("O valor inserido faz parte do vector");
            }
            else {
                System.out.println("Verificacao "+c+". O valor inserido nao faz parte do vector");
            }
            
        }
        
            
        
    }
    
}
    

