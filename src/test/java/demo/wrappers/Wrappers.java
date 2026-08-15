package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    private WebDriver driver;
    private WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Navigate to URL
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Find element
    public WebElement findElement(By locator) {
        return wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // Click element
    public void click(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );

        element.click();
    }

    // JavaScript click
    public void javascriptClick(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );

        org.openqa.selenium.JavascriptExecutor js =
            (org.openqa.selenium.JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].click();",
            element
        );
    }

    // Clear input
    public void clear(By locator) {
        WebElement element = findElement(locator);
        element.clear();
    }

    // Enter text
    public void sendKeys(By locator, String text) {
        WebElement element = findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Enter text and press Enter
    public void sendKeysAndEnter(By locator, String text) {
        WebElement element = findElement(locator);
        element.clear();
        element.sendKeys(text);
        element.submit();
    }

    // Get visible text
    public String getText(By locator) {
        return findElement(locator).getText().trim();
    }

    // Get attribute
    public String getAttribute(
        By locator,
        String attribute
    ) {
        return findElement(locator)
            .getAttribute(attribute);
    }

    // Find multiple elements
    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    // Get element text directly
    public String getElementText(WebElement element) {
        return element.getText().trim();
    }

    // Get attribute directly from WebElement
    public String getElementAttribute(
        WebElement element,
        String attribute
    ) {
        return element.getAttribute(attribute);
    }

    // Click WebElement
    public void clickElement(WebElement element) {
        wait.until(
            ExpectedConditions.elementToBeClickable(element)
        ).click();
    }

    // JavaScript click WebElement
    public void javascriptClickElement(WebElement element) {

        org.openqa.selenium.JavascriptExecutor js =
            (org.openqa.selenium.JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].click();",
            element
        );
    }

    // Wait for page
    public void waitForSeconds(int seconds)
        throws InterruptedException {

        Thread.sleep(seconds * 1000L);
    }
}