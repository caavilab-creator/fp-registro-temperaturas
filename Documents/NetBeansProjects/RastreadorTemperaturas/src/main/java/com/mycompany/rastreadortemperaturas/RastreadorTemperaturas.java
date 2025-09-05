/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rastreadortemperaturas;

/**
 *
 * @author ADMINISTRATOR
 */
// Voy a utilizar la clase Random para generar números pseudoaleatorios osea aleatorios.
import java.util.Random;
public class RastreadorTemperaturas {
    public static void main(String[] args) {
        // DefiniMOS las listas de referencia
        // Utilizamos final para definir valores que son fijos y no van a cambiar durante la ejecución del programa.
        final int NUM_CIUDADES = 2;
        final int NUM_SEMANAS = 2;
        final int NUM_DIAS = 7;
        String[] ciudades = {"Santa Rosa el Oro", "Francisco de Orellana"};
        // Declaramos la matriz 3D: [ciudad][día][semana]
        double[][][] temperaturas = new double[NUM_CIUDADES][NUM_SEMANAS][NUM_DIAS];
        // Declaramos nuetra variable Random como temperature diferente a la primera variable declarada double 
        //como temperaturas para que no haya error de duplicidad.
        Random temperature = new Random();
        // Llenamos la matriz con temperaturas aleatorias (puse como ejemplo. entre 10.0 y 30.0)
        for (int c = 0; c < NUM_CIUDADES; c++) {
            for (int s = 0; s < NUM_SEMANAS; s++) {
                for (int d = 0; d < NUM_DIAS; d++) {
                    temperaturas[c][s][d] = 10.0 + (30.0 - 10.0) * temperature.nextDouble();
        }
        }
    }
        // Calculamos y mostramos los promedios
        System.out.println("--- PROMEDIOS DE TEMPERATURAS SEMANALES ---");

        for (int c = 0; c < NUM_CIUDADES; c++) {
            System.out.println("\nCiudad: " + ciudades[c]);
            
            for (int s = 0; s < NUM_SEMANAS; s++) {
                double sumaSemanal = 0.0;
                
                //Utilizamos un Bucle For para sumar las temperaturas de los 7 días.
                for (int d = 0; d < NUM_DIAS; d++) {
                    sumaSemanal += temperaturas[c][s][d];
                }
                
                double promedioSemanal = sumaSemanal / NUM_DIAS;
                
                // Mostramos el promedio de la semana con 2 decimales
                System.out.printf("  - Semana %d: %.2f°C\n", (s + 1), promedioSemanal);
            }
        }
    }
}

