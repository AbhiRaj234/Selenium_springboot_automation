package com.automation.data;

import java.util.HashMap;
import java.util.Map;

/**
 * Test Data Management for Automation Tests
 */
public class TestDataManager {

    /**
     * Get valid login credentials
     */
    public static Map<String, String> getValidLoginCredentials() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "student");
        credentials.put("password", "Password123");
        return credentials;
    }

    /**
     * Get invalid login credentials
     */
    public static Map<String, String> getInvalidLoginCredentials() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", "invaliduser");
        credentials.put("password", "invalidpassword");
        return credentials;
    }

    /**
     * Get test URLs
     */
    public static Map<String, String> getTestUrls() {
        Map<String, String> urls = new HashMap<>();
        urls.put("login", "https://practicetestautomation.com/practice-test-login/");
        urls.put("dashboard", "https://practicetestautomation.com/logged-in-page/");
        return urls;
    }

    /**
     * Get test user data
     */
    public static Map<String, String> getTestUserData() {
        Map<String, String> userData = new HashMap<>();
        userData.put("firstName", "Test");
        userData.put("lastName", "User");
        userData.put("email", "testuser@example.com");
        return userData;
    }
}

