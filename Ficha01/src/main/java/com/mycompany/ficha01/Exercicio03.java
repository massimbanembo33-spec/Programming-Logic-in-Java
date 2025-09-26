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
public class Exercicio03 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe as horas trabalhadas no mes: ");
        double HT = scanner.nextDouble();
        
        System.out.print("Informe o valor por hora trabalhada: ");
        double VH = scanner.nextDouble();
        
        System.out.print("Informe o percentual de desconto: ");
        double PD = scanner.nextDouble();
        
        double SB = HT * VH;
        
        double TD = (PD / 100) * SB;
        
        double SL = SB - PD;
        
        System.out.print("As horas trabalhadas foram "+HT+"h, o salario bruto foi de "+SB+"MT, com o desconto de "+TD+"MT, o salario liquido fica de "+SL+"MT");
    
       
    
    }
    
}
