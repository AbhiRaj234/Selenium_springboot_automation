package com.automation.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Utility class for common WebDriver actions
 */
public class WebElementUtils {

    private static final Logger logger = LoggerFactory.getLogger(WebElementUtils.class);

    /**
     * Wait for element to be clickable and click
     */
    public static void clickElement(WebDriver driver, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            logger.info("Element clicked successfully");
        } catch (Exception e) {
            logger.error("Error clicking element: ", e);
        }
    }

    /**
     * Wait for element to be visible and send keys
     */
    public static void sendKeys(WebDriver driver, WebElement element, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(text);
            logger.info("Text sent to element: {}", text);
        } catch (Exception e) {
            logger.error("Error sending keys: ", e);
        }
    }

    /**
     * Get text from element
     */
    public static String getText(WebDriver driver, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.getText();
        } catch (Exception e) {
            logger.error("Error getting text: ", e);
            return "";
        }
    }

    /**
     * Execute JavaScript
     */
    public static Object executeScript(WebDriver driver, String script, Object... args) {
        try {
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            return jsExecutor.executeScript(script, args);
        } catch (Exception e) {
            logger.error("Error executing script: ", e);
            return null;
        }
    }

    /**
     * Scroll to element
     */
    public static void scrollToElement(WebDriver driver, WebElement element) {
        try {
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
            logger.info("Scrolled to element");
        } catch (Exception e) {
            logger.error("Error scrolling to element: ", e);
        }
    }

    /**
     * Wait for element to be present
     */
    public static WebElement waitForElement(WebDriver driver, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            logger.error("Error waiting for element: ", e);
            return null;
        }
    }
}

