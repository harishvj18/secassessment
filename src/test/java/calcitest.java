import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class calcitest {

    private final calci calculator = new calci();

    @Test
    void testAddition() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testSubtraction() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testMultiplication() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(6, 0));
    }

    @Test
    void testModulus() {
        assertEquals(1, calculator.modulus(10, 3));
    }

    @Test
    void testModulusByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.modulus(10, 0));
    }

    @Test
    void testPower() {
        assertEquals(8.0, calculator.power(2, 3), 0.0001);
    }

    @Test
    void testSquareRoot() {
        assertEquals(4.0, calculator.squareRoot(16), 0.0001);
    }

    @Test
    void testSquareRootOfNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.squareRoot(-4));
    }
}
