package driver;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class FirefoxFactory extends AbstractDriverInitializer {
    @Override
    public WebDriver startDriver() {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        FirefoxProfile profile = new FirefoxProfile();

        profile.setPreference("dom.webnotifications.enabled", false);
        profile.setPreference("signon.rememberSignons", false);
        profile.setPreference("signon.autofillForms", false);
        profile.setPreference("extensions.enabledScopes", 0);

        firefoxOptions.setProfile(profile);
        firefoxOptions.setPageLoadStrategy(PageLoadStrategy.NORMAL);

        return new FirefoxDriver(firefoxOptions);
    }
}

