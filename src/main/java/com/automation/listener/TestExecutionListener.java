package com.automation.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Test Execution Listener for logging and reporting
 */
public class TestExecutionListener {

    private static final Logger logger = LoggerFactory.getLogger(TestExecutionListener.class);

    /**
     * Called when test starts
     */
    public void onTestStart(String testName) {
        logger.info("========================================");
        logger.info("TEST STARTED: {}", testName);
        logger.info("Time: {}", System.currentTimeMillis());
        logger.info("========================================");
    }

    /**
     * Called when test passes
     */
    public void onTestPass(String testName) {
        logger.info("✓ TEST PASSED: {}", testName);
        logger.info("Time: {}", System.currentTimeMillis());
    }

    /**
     * Called when test fails
     */
    public void onTestFail(String testName, Throwable throwable) {
        logger.error("✗ TEST FAILED: {}", testName);
        logger.error("Error: ", throwable);
        logger.error("Time: {}", System.currentTimeMillis());
    }

    /**
     * Called when test skips
     */
    public void onTestSkip(String testName, String reason) {
        logger.warn("⊙ TEST SKIPPED: {} - Reason: {}", testName, reason);
        logger.warn("Time: {}", System.currentTimeMillis());
    }

    /**
     * Called when test ends
     */
    public void onTestEnd(String testName) {
        logger.info("========================================");
        logger.info("TEST ENDED: {}", testName);
        logger.info("Time: {}", System.currentTimeMillis());
        logger.info("========================================");
    }
}

