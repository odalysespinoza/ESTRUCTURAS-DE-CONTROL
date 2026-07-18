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

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su calificación (0-10):");
        double calificación = sc.nextDouble();
        
        if (calificación >= 9){
        System.out.println("Excelente");
        
        } else if (calificación >= 8){
        System.out.println("Muy bueno");
        
        } else if (calificación >= 7){
        System.out.println("Bueno"); 
        
        } else if (calificación >= 5){
        System.out.println("Regular");
        
        } else if (calificación >= 0){
        System.out.println("Deficiente");
        } else {
            System.out.println("Calificación inválida");
        }
    }
}
