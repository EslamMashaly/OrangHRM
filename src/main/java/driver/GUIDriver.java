package driver;

import org.openqa.selenium.WebDriver;

public class GUIDriver {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private GUIDriver() {
    }

    //initialize the driver based on the browser type
    public static void initializeDriver(String browserType) {
        WebDriver driver = DriverFactoryProducer.getFactory(browserType).startDriver();
        setDriver(driver);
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

    public static void quitDriver() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove(); // Clear the ThreadLocal reference
        }
    }
}
