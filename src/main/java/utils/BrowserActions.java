package utils;

import org.openqa.selenium.WebDriver;

public class BrowserActions {
    private BrowserActions() {
    }

    public static void goToURL(WebDriver driver, String url) {
        driver.get(url);
        Logging.info("Navigated to URL: " + url);
    }

    public static String getURL(WebDriver driver) {
        Logging.info("Getting current URL: " + driver.getCurrentUrl());
        return driver.getCurrentUrl();
    }
    public static void refreshPage(WebDriver driver) {
        driver.navigate().refresh();
        Logging.info("Page refreshed");
    }
    public static String getCookie(WebDriver driver, String cookieName) {
        if (driver.manage().getCookieNamed(cookieName) != null) {
            String cookieValue = driver.manage().getCookieNamed(cookieName).getValue();
            Logging.info("Retrieved cookie: " + cookieName + " with value: " + cookieValue);
            return cookieValue;
        } else {
            Logging.warn("Cookie not found: " + cookieName);
            return null;
        }
    }
}
