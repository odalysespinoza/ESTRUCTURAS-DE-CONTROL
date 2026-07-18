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

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String passwordCorrecta = "java2026";
        String intento;
         do {
             System.out.println("Ingresar contraseña:");
             intento = scanner.nextLine();
         } while (!intento.equals(passwordCorrecta));
          
        System.out.println("Acceso concedido.");
    }
}

