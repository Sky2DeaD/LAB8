import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathOperationsTest {

    private final MathOperations ops = new MathOperations();

    @Test
    void testFindMinPositiveSuccess() {
        assertEquals(1, ops.findMinPositive(new int[]{5, 2, 9, 1, 7}));
    }

    @Test
    void testFindMinPositiveNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            ops.findMinPositive(new int[]{5, -2, 3});
        });
    }

    @Test
    void testSumNegativeSuccess() {
        assertEquals(-10, ops.sumNegative(new int[]{-5, -2, -3}));
    }

    @Test
    void testSumNegativeInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            ops.sumNegative(new int[]{-5, 0, -3});
        });
    }

    @Test
    void testFibonacciSuccess() {
        assertEquals(13L, ops.fibonacci(7));
    }

    @Test
    void testFibonacciNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            ops.fibonacci(-3);
        });
    }

    @Test
    void testCalcCurrentSuccess() {
        assertEquals(3.0, ops.calcCurrent(12.0, 4.0), 1e-6);
    }

    @Test
    void testCalcCurrentNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            ops.calcCurrent(12.0, 0.0);
        });
    }
}
