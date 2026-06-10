import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // --- Multiply Tests ---
    @Test
    public void testMultiplyTwoPositiveNumbers() {
        assertEquals(15, calculator.multiply(3, 5));
    }

    @Test
    public void testMultiplyWithNegativeNumber() {
        assertEquals(-8, calculator.multiply(4, -2));
    }

    // --- Divide Tests ---
    @Test
    public void testStandardDivision() {
        assertEquals(5.0, calculator.divide(10, 2));
    }

    @Test
    public void testDecimalDivision() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    // --- TDD Error Handling Case ---
    @Test
    public void testDivisionByZeroThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}