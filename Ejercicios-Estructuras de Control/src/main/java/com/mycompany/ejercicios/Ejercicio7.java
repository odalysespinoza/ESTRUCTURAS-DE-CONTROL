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

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad = 0;
        double sumaTotal = 0;
        double numero;
        
        System.out.println("Ingresar números positivos (escriba un negativo para terminar):");
        while (true){
            numero = sc.nextDouble();
            if (numero < 0) break; //Nota: No contar el número negativo
            
            sumaTotal += numero;
            cantidad++;
        }
        
        System.out.println("Cantidad de números ingresados:" + cantidad);
        System.out.println("Suma total:" + sumaTotal);
    }
}
