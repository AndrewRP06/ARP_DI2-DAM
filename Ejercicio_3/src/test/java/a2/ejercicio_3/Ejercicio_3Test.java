package a2.ejercicio_3;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Ejercicio_3Test {

    @Test
    void maximoAdmiteNegativosRepetidosYDistintoOrden() {
        assertEquals(-2, Ejercicio_3.maximo(new int[]{-7, -2, -2, -9}));
        assertEquals(8, Ejercicio_3.maximo(new int[]{3, 8, 1, 8, -4}));
    }

    @Test
    void maximoRechazaArrayVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> Ejercicio_3.maximo(new int[]{}));
    }

    @Test
    void mediaCalculaConNegativosYRepetidos() {
        assertEquals(-3.0, Ejercicio_3.media(new int[]{-5, -3, -3, -1}));
        assertEquals(2.5, Ejercicio_3.media(new int[]{1, 4, 1, 4}));
    }

    @Test
    void mediaRechazaArrayVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> Ejercicio_3.media(new int[]{}));
    }

    @Test
    void contarParesCuentaNegativosRepetidosYArraysDeDistintaLongitud() {
        assertEquals(4, Ejercicio_3.contarPares(new int[]{-4, -3, 0, 2, 2, 7}));
        assertEquals(0, Ejercicio_3.contarPares(new int[]{1}));
        assertEquals(0, Ejercicio_3.contarPares(new int[]{}));
    }

    @Test
    void invertirConservaLongitudYRevierteElOrden() {
        int[] original = {-2, 4, 4, 7, 0};
        int[] resultado = Ejercicio_3.invertir(original);

        assertArrayEquals(new int[]{0, 7, 4, 4, -2}, resultado);
        assertEquals(original.length, resultado.length);
        assertArrayEquals(new int[]{-2, 4, 4, 7, 0}, original);
    }
}
