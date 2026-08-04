package ejercicio03;

import java.util.Scanner;

/**
 * Clase promedio.
 * 
 * Objetivo: Calcular el promedio de un conjunto de números.
 * 
 * Contenido temático:
 * - Arreglos: permiten almacenar múltiples valores.
 * - Ciclos for: recorren los elementos para lectura y suma.
 * - Operaciones aritméticas: división para obtener el promedio.
 * 
 * Ejemplo:
 * Ingrese: [4, 5, 6] → Resultado: 5
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class promedio {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario la cantidad de números,
     * luego lee cada uno, calcula la suma total y finalmente
     * obtiene el promedio dividiendo entre la cantidad ingresada.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Indique la cantidad de numeros ");
        System.out.println("decimales(,) y/o enteros positivos ");
            int cantidadNumero = teclado.nextInt();

        double[] numeros = new double[cantidadNumero];
        double suma = 0.0;

        // Se leen los números y se acumulan en suma
        for (int indiceNumero = 0; indiceNumero < cantidadNumero; indiceNumero++) {
            System.out.print("Ingrese número " + (indiceNumero + 1) + ": ");
            numeros[indiceNumero] = teclado.nextDouble();
            suma += numeros[indiceNumero];
        }

        // Se calcula el promedio final
        double promedio = (double) suma / cantidadNumero;

        // Se muestra el resultado
       System.out.printf("El promedio es: %.2f%n", promedio);

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
