package com.automation.hooks;

import com.automation.driver.DriverFactory;
import com.automation.utils.ReportUtils;
import com.automation.listener.PDFReportGenerator;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import com.automation.Application;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hooks for Cucumber test execution
 * Selenium SpringBoot Automation Framework
 * Handles setup and teardown for each scenario
 */
@ContextConfiguration(classes = Application.class)
public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    @Autowired
    private DriverFactory driverFactory;

    @Before
    public void setUp() {
        logger.info("========================================");
        logger.info("Starting test scenario at: {}", ReportUtils.getTimestamp());
        logger.info("========================================");
    }

    @After
    public void tearDown() {
        logger.info("========================================");
        logger.info("Ending test scenario at: {}", ReportUtils.getTimestamp());
        logger.info("========================================");

        // Close WebDriver
        try {
            driverFactory.quitDriver();
            logger.info("WebDriver closed successfully");
        } catch (Exception e) {
            logger.error("Error closing WebDriver: ", e);
        }
    }

    @After(order = 1)
    public void afterScenarioFailure() {
        logger.info("Test scenario completed");
        try {
            logger.info("Generating PDF test report...");
            PDFReportGenerator.generatePDFReport();
            logger.info("PDF report generated successfully at: " + PDFReportGenerator.getPDFReportPath());
        } catch (Exception e) {
            logger.error("Error generating PDF report: ", e);
        }
    }
}

