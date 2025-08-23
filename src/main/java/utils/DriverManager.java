package utils;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {
    }

    //initialize the driver based on the browser type
    public static void initializeDriver(String browserType) {
        WebDriver driver = BrowserManager.getBrowser(browserType);
        setDriver(driver);
    }

    public static void quitDriver() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove(); // Clear the ThreadLocal reference
        }
    }

    public static void setDriver(WebDriver driver) {
        driverThreadLocal.set(driver);
    }

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            throw new IllegalStateException("WebDriver not set. Please set the WebDriver before using it.");
        }
        return driverThreadLocal.get();
    }
}
