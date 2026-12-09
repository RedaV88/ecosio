package com.ecosio.driver;

import java.util.Locale;

public enum Browser {
    CHROME,
    FIREFOX,
    EDGE;

    public static Browser from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Browser is not set. Use chrome, firefox, or edge.");
        }
        try {
            return Browser.valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Unsupported browser '" + value + "'. Supported values: chrome, firefox, edge.", ex);
        }
    }
}
