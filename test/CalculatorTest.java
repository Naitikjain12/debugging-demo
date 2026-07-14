import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void divide_returnsQuotientForEvenDivision() {
        assertEquals(5, Calculator.divide(10, 2));
    }

    @Test
    void divide_truncatesResultForIntegerDivision() {
        assertEquals(3, Calculator.divide(7, 2));
    }

    @Test
    void divide_handlesNegativeNumbers() {
        assertEquals(-4, Calculator.divide(-12, 3));
    }

    @Test
    void calculateAverage_returnsAverageForSingleElement() {
        int[] numbers = {42};

        assertEquals(42, Calculator.calculateAverage(numbers));
    }

    @Test
    void calculateAverage_returnsAverageForMultipleElements() {
        int[] numbers = {10, 20, 30};

        assertEquals(20, Calculator.calculateAverage(numbers));
    }

    @Test
    void calculateAverage_truncatesToIntegerAverage() {
        int[] numbers = {1, 2};

        assertEquals(1, Calculator.calculateAverage(numbers));
    }

    @Test
    void divide_throwsWhenDivisorIsZero() {
        assertThrows(ArithmeticException.class, () -> Calculator.divide(10, 0));
    }
}
