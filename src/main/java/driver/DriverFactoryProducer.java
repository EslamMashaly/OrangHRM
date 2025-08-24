package driver;

import org.openqa.selenium.WebDriver;

public class DriverFactoryProducer {
    public static AbstractDriverInitializer getFactory(String browserName) {
        return switch (browserName.toLowerCase()) {
            case "chrome" -> new ChromeFactory();
            case "firefox" -> new FirefoxFactory();
            case "edge" -> new EdgeFactory();
            default -> throw new IllegalArgumentException("Browser not supported: " + browserName);
        };
    }
}
