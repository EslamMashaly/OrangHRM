package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Assertions;
import utils.BrowserActions;
import utils.CustomSoftAssertions;
import utils.ElementActions;

public class LoginPage {
    //Variables
    private WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By homePageTitle = By.className("app_logo");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    //Navigation
    public void goToLoginPage() {
        BrowserActions.goToURL(driver, "https://www.saucedemo.com/");
    }

    //Actions
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage enterUsername(String username) {
        ElementActions.sendData(driver, usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        ElementActions.sendData(driver, passwordField, password);
        return this;
    }

    public LoginPage clickOnLoginButton() {
        ElementActions.clickOnElement(driver, loginButton);
        return this;
    }

    public String getErrorMessage() {
        return ElementActions.getTheText(driver, errorMessage);
    }

    //Validations
    public void validateSuccessfulLogin() {
        Assertions.validateEquals(ElementActions.getTheText(driver, homePageTitle), "Swag Labs");
    }

    public void validateFailedLogin() {
        Assertions.validateEquals(getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    }

    public void softValidateSuccessfulLogin() {
        CustomSoftAssertions.customSoftAssertions.assertEquals(BrowserActions.getURL(driver), "https://www.sauceddemo.com/inventory.html", "URL after login is not as expected");
        CustomSoftAssertions.customSoftAssertions.assertEquals(ElementActions.getTheText(driver, homePageTitle), "Swag Ladbs", "Home page title is not as expected");
    }
}
