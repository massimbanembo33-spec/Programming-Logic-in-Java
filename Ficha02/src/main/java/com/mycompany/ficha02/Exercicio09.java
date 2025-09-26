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
public class Exercicio09 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o seu codigo de estudante: ");
        long cod = scanner.nextLong();
        
        System.out.print("Informe a sua primeira nota: ");
        double n1 = scanner.nextDouble();
        
        System.out.print("Informe a sua segunda nota: ");
        double n2 = scanner.nextDouble();
        
        System.out.print("Informe a sua terceira nota: ");
        double n3 = scanner.nextDouble();
        
        if ((n1 >= n2) && (n1 >= n3)){
            
            double media = (n1*4 + n2*3 + n3*3)/10;
            
            if (media >= 10){
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido APROVADO com a seguinte media: "+media);
            }
            else {
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido REPROVADO com a seguinte media: "+media);
            }
            
        }
        else if ((n2 > n1) && (n2 > n3)){
            
            double media = (n1*3 + n2*4 + n3*3)/10;
            
            if (media >= 10){
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido APROVADO com a seguinte media: "+media);
            }
            else {
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido REPROVADO com a seguinte media: "+media);
            }
        }
        else if ((n3 > n1) && (n3 > n2)){
            
            double media = (n1*3 + n2*3 + n3*4)/10;
            
            if (media >= 10){
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido APROVADO com a seguinte media: "+media);
            }
            else {
                System.out.print("O estudante de codigo: "+cod+", obteve as seguintes notas: "+n1+", "+n2+", "+n3+", tendo sido REPROVADO com a seguinte media: "+media);
            }
        }
 
    }
    
}
