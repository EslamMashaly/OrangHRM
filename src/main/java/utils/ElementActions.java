package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ElementActions {

    public static WebElement findElement(WebDriver driver, By locator) {
        Logging.info("Finding element: " + locator);
        return driver.findElement(locator);
    }
    public static List<WebElement> findElements(WebDriver driver, By locator) {
        Logging.info("Finding element: " + locator);
        return driver.findElements(locator);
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
        Waits.waitForElementToBeVisible(driver,locator);
        return findElement(driver, locator).getText();
    }

    public static Select staticDropDown(WebDriver driver, By dropDownLocator){
        Logging.info("Selecting from dropdown: " + dropDownLocator);
        Waits.waitForElementToBeClickable(driver, dropDownLocator);
        Scroll.scrollToElement(driver, dropDownLocator);
        return new Select(driver.findElement(dropDownLocator));
    }

}
