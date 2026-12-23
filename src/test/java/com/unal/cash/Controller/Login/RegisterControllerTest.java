package com.unal.cash.Controller.Login;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegisterControllerTest {

    @Test
    void optionalPlaceholdersAreZero() {
        assertEquals(0.0, RegisterController.parseOptionalDouble("no"), 0.0);
        assertEquals(0.0, RegisterController.parseOptionalDouble("NO"), 0.0);
        assertEquals(0.0, RegisterController.parseOptionalDouble(""), 0.0);
        assertEquals(0.0, RegisterController.parseOptionalDouble(null), 0.0);
    }

    @Test
    void numericValuesAreParsed() {
        assertEquals(40000.0, RegisterController.parseOptionalDouble("40000"), 0.0);
        assertEquals(0.0, RegisterController.parseOptionalDouble("0.0"), 0.0);
    }

    @Test
    void unexpectedValuesHaveAHelpfulError() {
        NumberFormatException exception = assertThrows(
                NumberFormatException.class,
                () -> RegisterController.parseOptionalDouble("invalid"));

        assertTrue(exception.getMessage().contains("Invalid numeric value: invalid"));
    }
}
