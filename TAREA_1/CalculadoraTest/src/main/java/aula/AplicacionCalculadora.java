package aula;

import java.util.Scanner;

/** Punto de entrada de la calculadora interactiva. */
public class AplicacionCalculadora {

    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("=== Calculadora ===");
            int opcion;
            do {
                mostrarMenu();
                opcion = leerEntero(entrada, "Elige una opcion: ");

                if (opcion >= 1 && opcion <= 4) {
                    int primerNumero = leerEntero(entrada, "Primer numero: ");
                    int segundoNumero = leerEntero(entrada, "Segundo numero: ");
                    try {
                        int resultado = calcular(calculadora, opcion, primerNumero, segundoNumero);
                        System.out.println("Resultado: " + resultado);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } else if (opcion != 0) {
                    System.out.println("Opcion no valida.");
                }
                System.out.println();
            } while (opcion != 0);
        }

        System.out.println("Hasta pronto.");
    }

    private static void mostrarMenu() {
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("0. Salir");
    }

    private static int leerEntero(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                return entrada.nextInt();
            }
            System.out.println("Introduce un numero entero valido.");
            entrada.next();
        }
    }

    private static int calcular(Calculadora calculadora, int opcion, int a, int b) {
        return switch (opcion) {
            case 1 -> calculadora.sumar(a, b);
            case 2 -> calculadora.restar(a, b);
            case 3 -> calculadora.multiplicar(a, b);
            case 4 -> calculadora.dividir(a, b);
            default -> throw new IllegalArgumentException("Opcion no valida");
        };
    }
}
