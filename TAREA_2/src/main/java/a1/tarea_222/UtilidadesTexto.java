package a1.tarea_222;

import java.util.Objects;

/**
 * Operaciones básicas sobre texto.
 *
 * <p>Todos los métodos rechazan {@code null} con {@link NullPointerException}.
 * Una cadena vacía tiene cero vocales y palabras, se invierte en otra cadena
 * vacía y se considera un palíndromo.</p>
 */
public final class UtilidadesTexto {

    private UtilidadesTexto() {
        // Clase de utilidades: no se instancia.
    }

    /** Cuenta vocales, incluidas las vocales acentuadas y la u con diéresis. */
    public static int contarVocales(String texto) {
        Objects.requireNonNull(texto, "texto no puede ser null");

        return (int) texto.codePoints()
                .filter(UtilidadesTexto::esVocal)
                .count();
    }

    /** Devuelve el texto con el orden de sus caracteres invertido. */
    public static String invertir(String texto) {
        Objects.requireNonNull(texto, "texto no puede ser null");
        return new StringBuilder(texto).reverse().toString();
    }

    /**
     * Comprueba si el texto se lee igual de izquierda a derecha que al revés,
     * sin distinguir mayúsculas/minúsculas ni caracteres de espacio.
     */
    public static boolean esPalindromo(String texto) {
        Objects.requireNonNull(texto, "texto no puede ser null");

        int[] caracteres = texto.codePoints()
                .filter(caracter -> !Character.isWhitespace(caracter))
                .map(Character::toLowerCase)
                .toArray();

        for (int izquierda = 0, derecha = caracteres.length - 1;
                izquierda < derecha; izquierda++, derecha--) {
            if (caracteres[izquierda] != caracteres[derecha]) {
                return false;
            }
        }
        return true;
    }

    /** Cuenta grupos de caracteres no blancos separados por espacios. */
    public static int contarPalabras(String texto) {
        Objects.requireNonNull(texto, "texto no puede ser null");

        boolean dentroDePalabra = false;
        int palabras = 0;

        for (int caracter : texto.codePoints().toArray()) {
            if (Character.isWhitespace(caracter)) {
                dentroDePalabra = false;
            } else if (!dentroDePalabra) {
                palabras++;
                dentroDePalabra = true;
            }
        }
        return palabras;
    }

    private static boolean esVocal(int caracter) {
        return switch (Character.toLowerCase(caracter)) {
            case 'a', 'e', 'i', 'o', 'u', 'á', 'é', 'í', 'ó', 'ú', 'ü' -> true;
            default -> false;
        };
    }
}
