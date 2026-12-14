package a1.tarea_222;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UtilidadesTextoTest {

    @Test
    void contarVocalesConTextoMixto() {
        assertEquals(5, UtilidadesTexto.contarVocales("Hola Mundo"));
    }

    @Test
    void contarVocalesReconoceMayusculasYAcentos() {
        assertEquals(6, UtilidadesTexto.contarVocales("ÁRBOL Ütil"));
    }

    @Test
    void contarVocalesEnCadenaVacia() {
        assertEquals(0, UtilidadesTexto.contarVocales(""));
    }

    @Test
    void contarVocalesConNullFalla() {
        assertThrows(NullPointerException.class, () -> UtilidadesTexto.contarVocales(null));
    }

    @Test
    void invertirTextoNormal() {
        assertEquals("odnum aloh", UtilidadesTexto.invertir("hola mundo"));
    }

    @Test
    void invertirConUnicode() {
        assertEquals("odnum 😀", UtilidadesTexto.invertir("😀 mundo"));
    }

    @Test
    void invertirCadenaVacia() {
        assertEquals("", UtilidadesTexto.invertir(""));
    }

    @Test
    void invertirConNullFalla() {
        assertThrows(NullPointerException.class, () -> UtilidadesTexto.invertir(null));
    }

    @Test
    void palindromoConNullFalla() {
        assertThrows(NullPointerException.class, () -> UtilidadesTexto.esPalindromo(null));
    }

    @Test
    void reconocePalindromoConEspaciosYMayusculas() {
        assertTrue(UtilidadesTexto.esPalindromo("Anita lava la tina"));
    }

    @Test
    void rechazaNoPalindromo() {
        assertFalse(UtilidadesTexto.esPalindromo("Java"));
    }

    @Test
    void cadenaVaciaEsPalindromo() {
        assertTrue(UtilidadesTexto.esPalindromo(""));
    }

    @Test
    void contarPalabrasConSeparadoresDistintos() {
        assertEquals(3, UtilidadesTexto.contarPalabras("uno  dos\ttres"));
    }

    @Test
    void contarPalabrasIgnoraEspaciosExtremos() {
        assertEquals(2, UtilidadesTexto.contarPalabras("  hola mundo  "));
    }

    @Test
    void contarPalabrasEnCadenaVacia() {
        assertEquals(0, UtilidadesTexto.contarPalabras(""));
    }

    @Test
    void contarPalabrasConNullFalla() {
        assertThrows(NullPointerException.class, () -> UtilidadesTexto.contarPalabras(null));
    }
}
