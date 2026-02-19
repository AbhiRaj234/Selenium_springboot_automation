package com.automation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Application Environment Configuration
 * Selenium SpringBoot Automation Framework
 * Reads from application-{profile}.properties files
 */
@Component
@ConfigurationProperties(prefix = "app")
public class AppConfig {

    private String environment;
    private String url;
    private int maxRetryAttempts;
    private int waitTimeout;
    private boolean debugMode;
    private boolean headlessMode;
    private boolean parallelExecution;

    // Getters and Setters
    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getMaxRetryAttempts() {
        return maxRetryAttempts;
    }

    public void setMaxRetryAttempts(int maxRetryAttempts) {
        this.maxRetryAttempts = maxRetryAttempts;
    }

    public int getWaitTimeout() {
        return waitTimeout;
    }

    public void setWaitTimeout(int waitTimeout) {
        this.waitTimeout = waitTimeout;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
    }

    public boolean isHeadlessMode() {
        return headlessMode;
    }

    public void setHeadlessMode(boolean headlessMode) {
        this.headlessMode = headlessMode;
    }

    public boolean isParallelExecution() {
        return parallelExecution;
    }

    public void setParallelExecution(boolean parallelExecution) {
        this.parallelExecution = parallelExecution;
    }

    @Override
    public String toString() {
        return "AppConfig{" +
                "environment='" + environment + '\'' +
                ", url='" + url + '\'' +
                ", maxRetryAttempts=" + maxRetryAttempts +
                ", waitTimeout=" + waitTimeout +
                ", debugMode=" + debugMode +
                ", headlessMode=" + headlessMode +
                ", parallelExecution=" + parallelExecution +
                '}';
    }
}

