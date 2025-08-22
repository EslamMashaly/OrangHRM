package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {

    public static WebElement findElement(WebDriver driver, By locator) {
        Waits.waitForElementToBeVisible(driver, locator);
        return driver.findElement(locator);
    }

    public static void clickOnElement(WebDriver driver, By locator) {
        Waits.waitForElementToBeClickable(driver, locator);
        driver.findElement(locator).click();
    }

    public static void sendData(WebDriver driver, By locator, String data) {
        findElement(driver, locator).sendKeys(data);
    }

    public static String getTheText(WebDriver driver, By locator) {
        return findElement(driver, locator).getText();
    }

}
