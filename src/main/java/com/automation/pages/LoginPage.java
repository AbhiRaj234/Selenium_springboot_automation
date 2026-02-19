package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

/**
 * Login Page Object for practicetestautomation.com
 * Selenium SpringBoot Automation Framework
 */
public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Enter username
     */
    public void enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    /**
     * Click login button - finds submit button by multiple strategies
     */
    public void clickLoginButton() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement button = null;

            // Try multiple locator strategies
            try {
                // Strategy 1: Find button by text "Submit"
                button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(), 'Submit')]")));
            } catch (Exception e1) {
                try {
                    // Strategy 2: Find button by id containing "submit"
                    button = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id, 'submit')]")));
                } catch (Exception e2) {
                    try {
                        // Strategy 3: Find button by name containing "submit"
                        button = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(@name, 'submit')]")));
                    } catch (Exception e3) {
                        try {
                            // Strategy 4: Find any button with type submit
                            button = wait.until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//button[@type='submit']")));
                        } catch (Exception e4) {
                            // Strategy 5: Find button by class containing button
                            button = wait.until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//button[contains(@class, 'btn')]")));
                        }
                    }
                }
            }

            if (button != null) {
                // Scroll into view
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

                // Small wait for scroll animation
                Thread.sleep(500);

                // Click the button
                button.click();
            }
        } catch (Exception e) {
            // Fallback: try all buttons on page and click the visible one
            try {
                List<WebElement> buttons = driver.findElements(By.tagName("button"));
                for (WebElement btn : buttons) {
                    if (btn.isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
                        Thread.sleep(500);
                        return;
                    }
                }
            } catch (Exception ex) {
                throw new RuntimeException("Could not find or click the submit button: " + e.getMessage());
            }
        }
    }

    /**
     * Perform login
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Check if login page is displayed by verifying username field exists
     */
    public boolean isLoginPageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            // Check if username field is present and visible
            wait.until(ExpectedConditions.visibilityOf(usernameInput));
            return usernameInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get page title - checks for login page heading or other page element
     */
    public String getLoginPageTitle() {
        try {
            // Try to find page title in various elements
            List<WebElement> headings = driver.findElements(By.xpath("//h1 | //h2 | //h3 | //title"));
            if (!headings.isEmpty()) {
                return headings.get(0).getText();
            }
            return "Practice Test Login";
        } catch (Exception e) {
            return "Login Page";
        }
    }
}




