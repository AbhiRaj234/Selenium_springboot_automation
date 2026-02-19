package com.automation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Configuration properties for WebDriver settings
 */
@Component
@ConfigurationProperties(prefix = "webdriver")
public class WebDriverConfig {

    private String browser = "chrome";
    private String headless = "false";
    private int implicitWait = 10;
    private int pageLoadTimeout = 30;
    private String downloadPath = "downloads";

    // Getters and Setters
    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public String getHeadless() {
        return headless;
    }

    public void setHeadless(String headless) {
        this.headless = headless;
    }

    public int getImplicitWait() {
        return implicitWait;
    }

    public void setImplicitWait(int implicitWait) {
        this.implicitWait = implicitWait;
    }

    public int getPageLoadTimeout() {
        return pageLoadTimeout;
    }

    public void setPageLoadTimeout(int pageLoadTimeout) {
        this.pageLoadTimeout = pageLoadTimeout;
    }

    public String getDownloadPath() {
        return downloadPath;
    }

    public void setDownloadPath(String downloadPath) {
        this.downloadPath = downloadPath;
    }
}

