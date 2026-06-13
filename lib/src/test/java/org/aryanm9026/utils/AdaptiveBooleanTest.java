package org.aryanm9026.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdaptiveBooleanTest {

    @Test
    void testAssertiveInputs() {
        assertTrue(AdaptiveBoolean.parse("yes"));
        assertTrue(AdaptiveBoolean.parse("true"));
        assertTrue(AdaptiveBoolean.parse("1"));
        assertTrue(AdaptiveBoolean.parse("yep"));
        assertTrue(AdaptiveBoolean.parse("  YeS  "));
        assertTrue(AdaptiveBoolean.parse("TRUE"));
    }

    @Test
    void testNegativeInputs() {
        assertFalse(AdaptiveBoolean.parse("no"));
        assertFalse(AdaptiveBoolean.parse("false"));
        assertFalse(AdaptiveBoolean.parse("0"));
        assertFalse(AdaptiveBoolean.parse("nope"));
        assertFalse(AdaptiveBoolean.parse("  nO  "));
        assertFalse(AdaptiveBoolean.parse("fAlSe"));
    }

    @Test
    void testNullAndEmptyInputs() {
        Exception nullException = assertThrows(IllegalArgumentException.class, () -> {
            AdaptiveBoolean.parse(null);
        });
        assertEquals("Input cannot be null or empty", nullException.getMessage());

        Exception emptyException = assertThrows(IllegalArgumentException.class, () -> {
            AdaptiveBoolean.parse("   ");
        });
        assertEquals("Input cannot be null or empty", emptyException.getMessage());
    }

    @Test
    void testInvalidInputs() {
        String invalidWord = "maybe";
        Exception invalidException = assertThrows(IllegalArgumentException.class, () -> {
            AdaptiveBoolean.parse(invalidWord);
        });
        assertEquals("Cannot parse boolean from: '" + invalidWord + "'", invalidException.getMessage());
    }
}