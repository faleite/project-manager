package xyz.faleite.projectmanager.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    @Test
    void shouldAddTwoNumbers() {
        int a = 10;
        int b = 20;

        int result = a + b;

        assertEquals(30, result);
    }
}
