package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {

    private final MathUtils mathUtils = new MathUtils();

    @Test
    public void testSumar() {
        assertEquals(5, mathUtils.sumar(2, 3), "2 + 3 debe ser 5");
        assertEquals(-1, mathUtils.sumar(-4, 3), "-4 + 3 debe ser -1");
    }

    @Test
    public void testRestar() {
        assertEquals(1, mathUtils.restar(4, 3), "4 - 3 debe ser 1");
        assertEquals(-7, mathUtils.restar(-4, 3), "-4 - 3 debe ser -7");
    }
}
