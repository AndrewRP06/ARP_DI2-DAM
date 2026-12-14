/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package a2.ejercicio_3;

/**
 *
 * @author ALUMNOS
 */
public class Ejercicio_3 {

    /**
     * Devuelve el mayor elemento del array.
     *
     * @param numeros valores que se van a examinar
     * @return el valor máximo
     * @throws IllegalArgumentException si el array está vacío
     */
public static int maximo(int[] numeros) {
        comprobarNoVacio(numeros);
        int maximo = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
        }
        return maximo;
    }
    
    
    /**
     * Calcula la media aritmética de los elementos del array.
     *
     * @param numeros valores que se van a promediar
     * @return la media de los valores
     * @throws IllegalArgumentException si el array está vacío
     */
public static double media(int[] numeros) {
        comprobarNoVacio(numeros);

        long suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        return (double) suma / numeros.length;
    }

    
    /**
     * Cuenta cuántos elementos pares contiene el array.
     *
     * @param numeros valores que se van a revisar
     * @return cantidad de números pares
     */
public static int contarPares(int[] numeros) {
        int pares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                pares++;
            }
        }
        return pares;
    }

    
    /**
     * Crea una copia del array con los elementos en orden inverso.
     *
     * @param numeros array original
     * @return una copia invertida, sin modificar el array original
     */
public static int[] invertir(int[] numeros) {
        int[] invertido = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }
        return invertido;
    }

    
private static void comprobarNoVacio(int[] numeros) {
        if (numeros == null) {
            throw new IllegalArgumentException("El array no puede ser null");
        }
        if (numeros.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío");
        }
    }
}
