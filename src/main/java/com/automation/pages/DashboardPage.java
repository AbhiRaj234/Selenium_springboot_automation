package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Dashboard Page Object
 */
public class DashboardPage extends BasePage {

    @FindBy(xpath = "//span[@class='title']")
    private WebElement dashboardTitle;

    @FindBy(id = "logout-button")
    private WebElement logoutButton;

    @FindBy(className = "user-info")
    private WebElement userInfo;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if dashboard is displayed
     */
    public boolean isDashboardDisplayed() {
        try {
            return dashboardTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get dashboard title
     */
    public String getDashboardTitle() {
        return dashboardTitle.getText();
    }

    /**
     * Click logout button
     */
    public void clickLogout() {
        logoutButton.click();
    }

    /**
     * Get user information
     */
    public String getUserInfo() {
        return userInfo.getText();
    }

    /**
     * Perform logout
     */
    public void logout() {
        clickLogout();
    }
}

