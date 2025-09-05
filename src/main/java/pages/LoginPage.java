package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BrowserActions;
import utils.ElementActions;

public class LoginPage {
    //Variables
    private WebDriver driver;
    private final By usernameField = By.cssSelector("input[placeholder='Username']");
    private final By passwordField = By.cssSelector("input[placeholder='Password']");
    private final By loginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage goToLoginPage(String url) {
        BrowserActions.goToURL(driver, url);
        return this;
    }

    public LoginPage enterUsername(String username) {
        ElementActions.type(driver, usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        ElementActions.type(driver, passwordField, password);
        return this;
    }

    public DashboardPage clickOnLoginButton() {
        ElementActions.clickOnElement(driver, loginButton);
        return new DashboardPage(driver);
    }
}
