package com.automation.enums;

/**
 * Browser enumeration
 */
public enum Browser {
    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge"),
    SAFARI("safari");

    private final String name;

    Browser(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static Browser fromString(String value) {
        for (Browser browser : Browser.values()) {
            if (browser.name.equalsIgnoreCase(value)) {
                return browser;
            }
        }
        return CHROME; // Default to Chrome
    }
}

