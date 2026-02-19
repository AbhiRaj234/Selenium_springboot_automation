package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import com.automation.Application;
import com.automation.driver.DriverFactory;
import com.automation.pages.BasePage;
import com.automation.utils.WebElementUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Extended Step Definitions for Common Actions
 * These steps can be reused across multiple feature files
 */
@ContextConfiguration
@SpringBootTest
//@ContextConfiguration(classes = Application.class)
public class CommonSteps {

    private static final Logger logger = LoggerFactory.getLogger(CommonSteps.class);

    @Autowired
    private DriverFactory driverFactory;

    private WebDriver driver;

    private void getDriver() {
        if (driver == null) {
            driver = driverFactory.getDriver();
        }
    }

    // Navigation Steps

    @Given("User opens browser")
    public void userOpensBrowser() {
        getDriver();
        logger.info("Browser opened successfully");
    }

    @When("User navigates to {string}")
    public void userNavigatesTo(String url) {
        getDriver();
        driver.navigate().to(url);
        logger.info("Navigated to: {}", url);
    }

    @When("User goes back")
    public void userGoesBack() {
        getDriver();
        driver.navigate().back();
        logger.info("Navigated back");
    }

    @When("User goes forward")
    public void userGoesForward() {
        getDriver();
        driver.navigate().forward();
        logger.info("Navigated forward");
    }

    @When("User refreshes the page")
    public void userRefreshesPage() {
        getDriver();
        driver.navigate().refresh();
        logger.info("Page refreshed");
    }

    // Assertion Steps

    @Then("Page title should be {string}")
    public void pageTitleShouldBe(String expectedTitle) {
        getDriver();
        String actualTitle = driver.getTitle();
        assertEquals(expectedTitle, actualTitle, "Page title mismatch");
        logger.info("Page title verified: {}", expectedTitle);
    }

    @Then("Page URL should contain {string}")
    public void pageUrlShouldContain(String urlPart) {
        getDriver();
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains(urlPart), "URL does not contain: " + urlPart);
        logger.info("URL verified to contain: {}", urlPart);
    }

    @Then("Current URL should be {string}")
    public void currentUrlShouldBe(String expectedUrl) {
        getDriver();
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl, "URL mismatch");
        logger.info("URL verified: {}", expectedUrl);
    }

    // Element Visibility Steps

    @Then("Element with id {string} should be visible")
    public void elementWithIdShouldBeVisible(String elementId) {
        getDriver();
        boolean isVisible = driver.findElement(By.id(elementId)).isDisplayed();
        assertTrue(isVisible, "Element with id '" + elementId + "' is not visible");
        logger.info("Element visible: {}", elementId);
    }

    @Then("Element with xpath {string} should be visible")
    public void elementWithXpathShouldBeVisible(String xpath) {
        getDriver();
        boolean isVisible = driver.findElement(By.xpath(xpath)).isDisplayed();
        assertTrue(isVisible, "Element with xpath '" + xpath + "' is not visible");
        logger.info("Element visible: {}", xpath);
    }

    @Then("Element with css {string} should be visible")
    public void elementWithCssShouldBeVisible(String cssSelector) {
        getDriver();
        boolean isVisible = driver.findElement(By.cssSelector(cssSelector)).isDisplayed();
        assertTrue(isVisible, "Element with css '" + cssSelector + "' is not visible");
        logger.info("Element visible: {}", cssSelector);
    }

    @Then("Element with id {string} should not be visible")
    public void elementWithIdShouldNotBeVisible(String elementId) {
        getDriver();
        try {
            boolean isVisible = driver.findElement(By.id(elementId)).isDisplayed();
            assertFalse(isVisible, "Element with id '" + elementId + "' is visible but should not be");
        } catch (Exception e) {
            logger.info("Element not visible as expected: {}", elementId);
        }
    }

    // Element Interaction Steps

    @When("User clicks on element with id {string}")
    public void userClicksOnElementWithId(String elementId) {
        getDriver();
        driver.findElement(By.id(elementId)).click();
        logger.info("Clicked on element with id: {}", elementId);
    }

    @When("User clicks on element with xpath {string}")
    public void userClicksOnElementWithXpath(String xpath) {
        getDriver();
        driver.findElement(By.xpath(xpath)).click();
        logger.info("Clicked on element with xpath: {}", xpath);
    }

    @When("User enters {string} in element with id {string}")
    public void userEntersTextInElementWithId(String text, String elementId) {
        getDriver();
        driver.findElement(By.id(elementId)).clear();
        driver.findElement(By.id(elementId)).sendKeys(text);
        logger.info("Entered text '{}' in element with id: {}", text, elementId);
    }

    @When("User enters {string} in element with xpath {string}")
    public void userEntersTextInElementWithXpath(String text, String xpath) {
        getDriver();
        driver.findElement(By.xpath(xpath)).clear();
        driver.findElement(By.xpath(xpath)).sendKeys(text);
        logger.info("Entered text '{}' in element with xpath: {}", text, xpath);
    }

    // Text Verification Steps

    @Then("Element with id {string} should contain text {string}")
    public void elementWithIdShouldContainText(String elementId, String expectedText) {
        getDriver();
        String actualText = driver.findElement(By.id(elementId)).getText();
        assertTrue(actualText.contains(expectedText),
            "Element does not contain expected text. Expected: " + expectedText + ", Actual: " + actualText);
        logger.info("Element contains expected text: {}", expectedText);
    }

    @Then("Element with xpath {string} should contain text {string}")
    public void elementWithXpathShouldContainText(String xpath, String expectedText) {
        getDriver();
        String actualText = driver.findElement(By.xpath(xpath)).getText();
        assertTrue(actualText.contains(expectedText),
            "Element does not contain expected text. Expected: " + expectedText + ", Actual: " + actualText);
        logger.info("Element contains expected text: {}", expectedText);
    }

    // Wait Steps

    @When("User waits for {int} seconds")
    public void userWaitsForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            logger.info("Waited for {} seconds", seconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Thread interrupted: ", e);
        }
    }

    // Window Management Steps

    @When("User switches to new window")
    public void userSwitchesToNewWindow() {
        getDriver();
        String parentWindow = driver.getWindowHandle();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                logger.info("Switched to new window");
                break;
            }
        }
    }

    @When("User closes current window")
    public void userClosesCurrentWindow() {
        getDriver();
        driver.close();
        logger.info("Closed current window");
    }

    // Browser Actions

    @When("User maximizes browser window")
    public void userMaximizesBrowserWindow() {
        getDriver();
        driver.manage().window().maximize();
        logger.info("Browser window maximized");
    }

    @When("User clears browser cookies")
    public void userClearsBrowserCookies() {
        getDriver();
        driver.manage().deleteAllCookies();
        logger.info("Browser cookies cleared");
    }
}

