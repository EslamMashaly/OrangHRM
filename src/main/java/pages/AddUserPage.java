package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementActions;

import java.util.List;

public class AddUserPage {

    private WebDriver driver;
    private final By employeeNameField = By.cssSelector("input[placeholder='Type for hints...']");
    private final By employeeNameSuggestions = By.cssSelector("div[role='listbox'] > div");
    private final By userNameField = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input");
    private final By passwordField = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input");
    private final By confirmPasswordField = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input");
    private final By userRoleDropdown = By.cssSelector("div.oxd-select-text");
    private final By userStatusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");
    private final By dropdownOptions = By.cssSelector("div[role='listbox'] > div");

    private final By saveButton = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");

    public AddUserPage(WebDriver driver) {
        this.driver = driver;
    }
    public AddUserPage enterEmployeeName(String empName) throws InterruptedException {
        ElementActions.type(driver, employeeNameField, empName);
        Thread.sleep(3000);
        ElementActions.clickOnElement(driver, employeeNameSuggestions);
        return this;
    }

    public AddUserPage selectUserRole(String role) {
        ElementActions.clickOnElement(driver, userRoleDropdown);
        List<WebElement> options = ElementActions.findElements(driver, dropdownOptions);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(role)) {
                option.click();
                break;
            }
        }
        return this;
    }

    public AddUserPage selectStatus(String status) {
        ElementActions.clickOnElement(driver, userStatusDropdown);
        List<WebElement> options = ElementActions.findElements(driver, dropdownOptions);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(status)) {
                option.click();
                break;
            }
        }
        return this;
    }

    public AddUserPage enterUsername(String username) {
        ElementActions.type(driver, userNameField, username);
        return this;
    }

    public AddUserPage enterPassword(String password) {
        ElementActions.type(driver, passwordField, password);
        return this;
    }

    public AddUserPage confirmPassword(String password) {
        ElementActions.type(driver, confirmPasswordField, password);
        return this;
    }

    public AdminPage clickOnSaveButton() {
        ElementActions.clickOnElement(driver, saveButton);
        return new AdminPage(driver);
    }
}
