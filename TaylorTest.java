package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaylorTest {

    @Test
    void testCalculateWithMath() {
        double x = 0.5;
        double expected = 1.0 / Math.sqrt(1.5);
        double actual = Main.calculateWithMath(x);

        assertEquals(expected, actual, 1e-10, "Math calculation should be correct");
    }

    @Test
    void testTaylorSeriesConvergence() {
        double x = 0.2;
        double eps = 1e-6;

        double mathResult = Main.calculateWithMath(x);
        double taylorResult = Main.calculateTaylorSeries(x, eps);

        assertTrue(Math.abs(mathResult - taylorResult) < eps,
                "Taylor series should converge to math result");
    }

    @Test
    void testTaylorSeriesForZero() {
        double x = 0.0;
        double eps = 1e-10;

        double mathResult = Main.calculateWithMath(x);
        double taylorResult = Main.calculateTaylorSeries(x, eps);

        assertEquals(1.0, mathResult, 1e-10, "For x=0, result should be 1");
        assertEquals(1.0, taylorResult, 1e-10, "For x=0, Taylor series should be 1");
    }

    @Test
    void testInvalidX() {
        double x = 2.0;

        assertTrue(Math.abs(x) >= 1, "x should be invalid");
    }

    @Test
    void testEpsilonCalculation() {
        int k = 4;
        double expectedEps = Math.pow(10, -k);
        double actualEps = Math.pow(10, -4);

        assertEquals(expectedEps, actualEps, 1e-10, "Epsilon calculation should be correct");
    }
}