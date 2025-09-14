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
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].style.border='3px solid red'", element);
        } catch (Exception e) {
            System.out.println("Highlight failed: " + e.getMessage());
        }
        return element;
    }

    
    public String getAttribute(WebElement element, String attributeName) {
        try {
            return element.getAttribute(attributeName);
        } catch (Exception e) {
            System.out.println("Unable to get attribute: " + e.getMessage());
            return null;
        }
    }

    
    public boolean click(By locator) {
        try {
            WebElement element = findElement(locator);
            highlight(element);
            element.click();
            return true;
        } catch (Exception e) {
            System.out.println("Click failed: " + e.getMessage());
            return false;
        }
    }

    
    public boolean typeText(By locator, String text) {
        try {
            WebElement element = findElement(locator);
            highlight(element);
            element.clear();
            element.sendKeys(text);
            return true;
        } catch (Exception e) {
            System.out.println("Typing failed: " + e.getMessage());
            return false;
        }
    }

    
    public WebElement waitUntilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    
    public boolean isDisplayed(By locator) {
        try {
            return findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

	public void navigateTo(String url) {
		
		driver.get(url);
		
	}
}
