package com.org;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    private Stack<String> stack;

    @BeforeEach
    void setUp() {
        stack = new Stack<>();
    }

    @Test
    void newStackShouldBeEmpty() {
        // Assert: Sprawdzamy, czy nowy stos jest na pewno pusty
        assertTrue(stack.isEmpty(), "Nowo utworzony stos powinien być pusty");
    }

    @Test
    void pushShouldAddElementToStack() {
        // Act: Wykonujemy akcję
        stack.push("Pierwszy");

        // Assert: Sprawdzamy stan
        assertFalse(stack.isEmpty(), "Stos nie powinien być pusty po dodaniu elementu");
        assertEquals("Pierwszy", stack.peek(), "Metoda peek powinna zwrócić ostatnio dodany element");
    }

    @Test
    void popShouldReturnAndRemoveTopElement() {
        // Arrange: Przygotowujemy dane
        stack.push("A");
        stack.push("B");

        // Act & Assert
        assertEquals("B", stack.pop(), "Powinien zdjąć i zwrócić element 'B'");
        assertEquals("A", stack.peek(), "Na szczycie powinien teraz zostać element 'A'");
    }

    @Test
    void popOnEmptyStackShouldThrowException() {
        // Assert: Sprawdzamy, czy program rzuci odpowiedni wyjątek (Fail-Fast)
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            stack.pop(); // Ta akcja powinna wywołać błąd
        });
        
        assertEquals("Stos jest pusty! Nie można zdjąć elementu.", exception.getMessage());
    }

    @Test
    void pushNullShouldThrowException() {
        // Oczekujemy, że dodanie null rzuci wyjątek
        assertThrows(IllegalArgumentException.class, () -> {
            stack.push(null);
        });
    }
}