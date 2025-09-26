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
public class Exercicio06 {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Insira o comprimento do primeiro lado do triangulo: ");
        int x = scanner.nextInt();
        
        System.out.print("Insira o comprimento de outro lado do triangulo: ");
        int y = scanner.nextInt();
        
        System.out.print("Insira o comprimento do ultimo lado do triangulo: ");
        int z = scanner.nextInt();
        
        if ((x > y + z) || (y > x + z) || (z > x + y)){
            System.out.print("Os valores inseridos nao formam um triangulo!");
        }
        else if ((x == y) && (x == z)){
            System.out.print("Os valores formam um triangulo equilatero!");
        }
        else if ((x == y) || (x == z) || (y == z)){
            System.out.print("Os valores formam um triangulo isosceles!");
        }
        else {
            System.out.print("Os valores formam um triangulo escaleno!");
        }
    }
    
}
