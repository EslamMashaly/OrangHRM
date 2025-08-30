package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {

    public static WebElement findElement(WebDriver driver, By locator) {
        Logging.info("Element found: " + locator);
        return driver.findElement(locator);
    }

    public static void clickOnElement(WebDriver driver, By locator) {
        Waits.waitForElementToBeClickable(driver, locator);
        findElement(driver,locator).click();
        Logging.info("Clicked on element: " + locator);
    }

    public static void type(WebDriver driver, By locator, String data) {
        Waits.waitForElementToBeVisible(driver,locator);
        findElement(driver, locator).sendKeys(data);
        Logging.info("Typed '" + data + "' into element: " + locator);
    }

    public static String getTheText(WebDriver driver, By locator) {
        Logging.info("Getting text from element: " + locator);
        return findElement(driver, locator).getText();
    }

}
