/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios;

/**
 *
 * @author Odalys Maily Espinoza Medina <your.name at your.org>
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresar el primer número:");
        int n1 = sc.nextInt();
        System.out.print("Ingresar el segundo número:");
        int n2 = sc.nextInt();
        
        System.out.println("Suma:" + (n1 + n2));
        System.out.println("Resta:" + (n1 - n2));
        System.out.println("Multiplicación:" + (n1 * n2));
        System.out.println("División:" + (n1 / (double)n2));
        System.out.println("Residuo:" + (n1 % n2));          
    }
}
