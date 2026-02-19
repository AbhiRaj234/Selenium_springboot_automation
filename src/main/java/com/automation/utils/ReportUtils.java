package com.automation.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for generating reports and test data
 */
public class ReportUtils {

    private static final Logger logger = LoggerFactory.getLogger(ReportUtils.class);

    /**
     * Get current timestamp
     */
    public static String getTimestamp() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter);
    }

    /**
     * Get current date in specified format
     */
    public static String getCurrentDate(String format) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return now.format(formatter);
    }

    /**
     * Log test execution info
     */
    public static void logTestInfo(String testName, String status) {
        logger.info("Test: {} - Status: {} - Time: {}", testName, status, getTimestamp());
    }

    /**
     * Create report directory
     */
    public static void createReportDirectory() {
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("target/cucumber-reports"));
            logger.info("Report directory created");
        } catch (Exception e) {
            logger.error("Error creating report directory: ", e);
        }
    }
}

