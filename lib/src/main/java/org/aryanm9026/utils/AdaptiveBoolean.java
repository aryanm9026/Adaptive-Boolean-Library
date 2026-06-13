package org.aryanm9026.utils;

import java.util.Set;

public class AdaptiveBoolean {

    private static final Set<String> ASSERTIVE_INPUT = Set.of(
            "yes", "true", "ok", "1", "y", "t", "sure", "yep"
    );
    private static final Set<String> NEGATIVE_INPUT = Set.of(
            "no", "false", "nope", "0", "f", "nah", "n"
    );

    public static boolean parse(String s) {

        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }

        String normalizedString = s.toLowerCase().trim();

        if (ASSERTIVE_INPUT.contains(normalizedString)) {
            return true;
        }

        if (NEGATIVE_INPUT.contains(normalizedString)) {
            return false;
        }

        throw new IllegalArgumentException("Cannot parse boolean from: '" + s + "'");
    }
}