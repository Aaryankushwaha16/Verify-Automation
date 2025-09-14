package coreUtilities.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonEvents {

    private WebDriver driver;
    private WebDriverWait wait;

    public CommonEvents(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement highlight(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid red'", element);
        return element;
    }

    public String getAttribute(WebElement element, String attributeName) {
        return element.getAttribute(attributeName);
    }

    public boolean click(By locator) {
        WebElement element = findElement(locator);
        highlight(element);
        element.click();
        return true;
    }

    public boolean typeText(By locator, String text) {
        WebElement element = findElement(locator);
        highlight(element);
        element.clear();
        element.sendKeys(text);
        return true;
    }

    public WebElement waitUntilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean isDisplayed(By locator) {
        return findElement(locator).isDisplayed();
    }

    public void navigateTo(String url) {
        driver.get(url);
    }
}
