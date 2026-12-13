package aula;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraTest {

    private final Calculadora calculadora = new Calculadora();

    @Test
    void sumaDosPositivos() {
        assertEquals(10, calculadora.sumar(4, 6));
    }

    @Test
    void sumaNegativoYCero() {
        assertEquals(-4, calculadora.sumar(-4, 0));
    }

    @Test
    void restaDosPositivos() {
        assertEquals(5, calculadora.restar(8, 3));
    }

    @Test
    void restaConNegativoYCero() {
        assertEquals(5, calculadora.restar(0, -5));
    }

    @Test
    void multiplicacionDosPositivos() {
        assertEquals(12, calculadora.multiplicar(3, 4));
    }

    @Test
    void multiplicacionNegativoYCero() {
        assertEquals(-12, calculadora.multiplicar(-3, 4));
        assertEquals(0, calculadora.multiplicar(0, -7));
    }

    @Test
    void divisionDosPositivosEsEntera() {
        assertEquals(3, calculadora.dividir(7, 2));
    }

    @Test
    void divisionConNegativoYCero() {
        assertEquals(-3, calculadora.dividir(-7, 2));
        assertEquals(0, calculadora.dividir(0, -2));
    }

    @Test
    void dividirPorCero() {
        Calculadora c = new Calculadora();
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> c.dividir(10, 0)
        );
        assertEquals("Divisor cero", ex.getMessage());
    }

}
