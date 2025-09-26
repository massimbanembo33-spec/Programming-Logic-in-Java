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
public class Exercicio05 {
    
    static Double Calculadora (int num1, int num2, char o){
        
        /*double op = 0;
        
        switch (operacao){
            case "soma":
                op = num1+num2;
                break;
            
            case "subtracao":
                op = num1-num2;
                break;
            
            case "divisao":
                op = num1/num2;
                break;
            
            case "multiplicacao":
                op = num1*num2;
                break;
            
            default:
                System.out.print("Operacao invalida!");
                break;
            }
    return op;
    */
        double op = 0;
    
        switch (o){
            case 'a':
            case 'A':
                op = num1+num2;
                break;
            
            case 's':
            case 'S':
                op = num1-num2;
                break;
            
            case 'd':
            case 'D':
                op = num1/num2;
                break;
            
            case 'm':
            case 'M':
                op = num1*num2;
                break;
            
            default:
                System.out.print("Operacao invalida!");
                break;
                }
    return op;
}
    public static void main (String [] args ){
        Scanner imput = new Scanner(System.in);
            
            System.out.print("Insira um numero: ");
            int num1 = imput.nextInt();
            
            System.out.print("Insira outro numero: ");
            int num2 = imput.nextInt();
            
            System.out.println("Selecione a operacao: ");
            System.out.println("(A/a) - Adicao");
            System.out.println("(S/s) - Subtracao");
            System.out.println("(D/d) - Divisao");
            System.out.println("(M/m) - Multiplicacao");
            System.out.println("Digite: ");
            //Em Java, o Scanner não tem um método direto como nextChar(). Então usamos um truque: lemos uma String e pegamos apenas o primeiro caractere com .charAt(0)
            char p = imput.next().charAt(0);
            
            double resultado = Calculadora(num1, num2, p);

            System.out.println(resultado);
    }
}
