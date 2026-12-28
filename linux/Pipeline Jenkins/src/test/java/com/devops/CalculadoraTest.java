
package com.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    Calculadora calculadora = new Calculadora();

    @Test
    public void testarSoma() {
        assertEquals(10, calculadora.somar(5, 5));
    }

    @Test
    public void testarSubtracao() {
        assertEquals(5, calculadora.subtrair(10, 5));
    }

    @Test
    public void testarMultiplicacao() {
        assertEquals(20, calculadora.multiplicar(4, 5));
    }

    @Test
    public void testarDivisao() {
        assertEquals(5.0, calculadora.dividir(10, 2));
    }

    @Test
    public void testarDivisaoPorZero() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculadora.dividir(10, 0)
        );
    }
}
