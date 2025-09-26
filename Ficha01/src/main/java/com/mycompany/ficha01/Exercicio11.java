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
public class Exercicio11 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe o tempo gasto na viagem: ");
        double Tempo = scanner.nextDouble();
        
        System.out.print("Informe a velocidade media do veiculo durante a viagem: ");
        double Velocidade = scanner.nextDouble();
        
        double Distancia = Tempo * Velocidade;
        double Litros_Usados = Distancia / 12;
        
        System.out.print("O valor da velocidade media foi de "+Velocidade+"Km/h, o tempo gasto na viagem foi de "+Tempo+"h, a distancia percorida foi de "+Distancia+"Km, a quantidade de litros utilizados nessa viagem e de "+Litros_Usados);
    }
    
}
