/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

/**
 *
 * @author reroes
 */
public class Ejemplo042 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        int suma = 0;
        double promedio;
        int[] arreglo1 = {1000, 1, 2, 2000, 300};
        String acumulador = "";

        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }

        // Calcular el promedio convirtiendo a double para conservar decimales
        promedio = (double)suma / arreglo1.length;
        acumulador = String.format("%sLa suma total es: %f\n",
                acumulador, suma);
        acumulador = String.format("%sEl promedio es: %.1f\n",
                acumulador, promedio);

        System.out.printf("%s\n", acumulador);
    }

}