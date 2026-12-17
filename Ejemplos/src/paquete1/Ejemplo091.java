/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo091 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        double[] promedios = {8.1, 9, 9.5, 10, 9.9};
        String[] estudiantes = {"Luis", "Ana", "Mónica", "José", "Juan"};
        String[] ciclos = {"Primero", "Segundo", "Tercero", "Primero", "Cuarto"};
        String[] carreras = {"Computación", "Derecho", "Medicina", "Arquitectura", "Economía"};

        String mensajeFinal = ""; // variable que acumula un reporte final

        
        for (int i = 0; i < promedios.length; i++) {
            mensajeFinal = String.format("%sEstudiante: %s - Ciclo: %s - Carrera: %s - promedio: %.4f\n",
                    mensajeFinal,
                    estudiantes[i].toUpperCase(),
                    ciclos[i],
                    carreras[i],
                    promedios[i]);
        }

        System.out.printf("%s\n", mensajeFinal);
    }

}
