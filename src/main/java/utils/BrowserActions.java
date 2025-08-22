package utils;

import org.openqa.selenium.WebDriver;

public class BrowserActions {
    private BrowserActions() {
    }

    public static void goToURL(WebDriver driver, String url) {
        driver.get(url);
    }

    public static String getURL(WebDriver driver) {
        return driver.getCurrentUrl();
    }
}
