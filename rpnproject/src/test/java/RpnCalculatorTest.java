package src.main.test.java;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;


class RpnCalculatorTest {

    private RpnCalculator calculator;

    @BeforeEach
    void setUp() {
        // Przed każdym testem tworzymy nowy, czysty kalkulator
        calculator = new RpnCalculator();
    }

    @Test
    void shouldEvaluateSingleNumber() {
        // Jeśli podamy tylko liczbę, kalkulator powinien po prostu ją zwrócić
        int result = calculator.evaluate("5");
        assertEquals(5, result, "Pojedyncza liczba powinna zwrócić samą siebie");
    }

    @Test
    void shouldEvaluateSimpleAddition() {
        // 2 3 + oznacza 2 + 3
        int result = calculator.evaluate("2 3 +");
        assertEquals(5, result, "2 3 + powinno dać 5");
    }

    @Test
    void shouldEvaluateSimpleSubtraction() {
        // W RPN kolejność ma znaczenie: 5 2 - oznacza 5 - 2
        int result = calculator.evaluate("5 2 -");
        assertEquals(3, result, "5 2 - powinno dać 3");
    }

    @Test
    void shouldEvaluateSimpleMultiplication() {
        // 4 3 * oznacza 4 * 3
        int result = calculator.evaluate("4 3 *");
        assertEquals(12, result, "4 3 * powinno dać 12");
    }

    @Test
    void shouldEvaluateComplexExpression() {
        // (2 + 3) * 5 w notacji RPN to: 2 3 + 5 *
        int result = calculator.evaluate("2 3 + 5 *");
        assertEquals(25, result, "2 3 + 5 * powinno dać 25");
    }

    @Test
    void shouldEvaluateSimpleDivision() {
        // 10 / 2 = 5
        assertEquals(5, calculator.evaluate("10 2 /"));
    }

    @Test
    void shouldThrowExceptionOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.evaluate("10 0 /");
        });
    }
}