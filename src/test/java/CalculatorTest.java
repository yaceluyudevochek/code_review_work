import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(15, calculator.add(10, 5));
        assertEquals(0, calculator.add(-5, 5));
        assertEquals(-8, calculator.add(-5, -3));
    }

    @Test
    void dif() {
        assertEquals(5, calculator.dif(10, 5));
        assertEquals(-5, calculator.dif(5, 10));
        assertEquals(0, calculator.dif(7, 7));
    }

    @Test
    void div() {
        assertEquals(5, calculator.div(10, 2));
        assertEquals(-5, calculator.div(-10, 2));
        assertEquals(3, calculator.div(7, 2));
        assertThrows(ArithmeticException.class,
                () -> calculator.div(10, 0));
    }

    @Test
    void times() {
        assertEquals(50, calculator.times(10, 5));
        assertEquals(0, calculator.times(10, 0));
        assertEquals(-20, calculator.times(-4, 5));
    }

    @Test
    void solver() {
        assertEquals(50, calculator.solver());
    }
    
    @Test
    void solverSecond() {
        assertEquals(68, calculator.solverSecond());
    }
}
