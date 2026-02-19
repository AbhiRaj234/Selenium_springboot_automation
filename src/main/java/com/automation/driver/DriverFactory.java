package com.automation.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.automation.config.WebDriverConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * WebDriver Factory to manage WebDriver instances
 */
@Component
public class DriverFactory {

    private static final Logger logger = LoggerFactory.getLogger(DriverFactory.class);

    @Autowired
    private WebDriverConfig webDriverConfig;

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    /**
     * Initialize WebDriver based on configuration
     */
    public WebDriver initializeDriver() {
        WebDriver driver = null;
        String browser = webDriverConfig.getBrowser().toLowerCase();

        try {
            switch (browser) {
                case "chrome":
                    driver = initializeChromeDriver();
                    break;
                case "firefox":
                    driver = initializeFirefoxDriver();
                    break;
                default:
                    driver = initializeChromeDriver();
                    logger.warn("Unknown browser: {}. Using Chrome as default.", browser);
            }

            // Set timeouts
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(webDriverConfig.getImplicitWait()));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(webDriverConfig.getPageLoadTimeout()));

            // Maximize window
            driver.manage().window().maximize();

            logger.info("WebDriver initialized successfully for browser: {}", browser);
            driverThreadLocal.set(driver);

        } catch (Exception e) {
            logger.error("Error initializing WebDriver: ", e);
        }

        return driver;
    }

    /**
     * Initialize Chrome Driver
     */
    private WebDriver initializeChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if ("true".equalsIgnoreCase(webDriverConfig.getHeadless())) {
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        return new ChromeDriver(options);
    }

    /**
     * Initialize Firefox Driver
     */
    private WebDriver initializeFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        if ("true".equalsIgnoreCase(webDriverConfig.getHeadless())) {
            options.addArguments("--headless");
        }

        return new FirefoxDriver(options);
    }

    /**
     * Get WebDriver instance from ThreadLocal
     */
    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    /**
     * Quit WebDriver and remove from ThreadLocal
     */
    public void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            logger.info("WebDriver quit successfully");
        }
    }

    /**
     * Close current window
     */
    public void closeDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.close();
            logger.info("WebDriver window closed");
        }
    }
}

