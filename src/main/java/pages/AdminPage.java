package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementActions;

import java.util.List;

public class AdminPage {
    private WebDriver driver;
    private final By numberOfRecords = By.cssSelector("div.orangehrm-horizontal-padding.orangehrm-vertical-padding span.oxd-text.oxd-text--span");
    private final By addButton = By.cssSelector("button[class='oxd-button oxd-button--medium oxd-button--secondary']");
    private final By userNameSearchField = By.cssSelector("div[class='oxd-input-group oxd-input-field-bottom-space'] div input[class='oxd-input oxd-input--active']");
    private final By userRoleDropdown = By.cssSelector("div.oxd-select-text");
    private final By employeeNameSearchField = By.cssSelector("input[placeholder='Type for hints...']");
    private final By employeeNameSuggestions = By.cssSelector("div[role='listbox'] > div");
    private final By userStatusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");
    private final By dropdownOptions = By.cssSelector("div[role='listbox'] > div");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By deleteButton = By.cssSelector("div[class='orangehrm-container'] button:nth-child(1)");
    private final By confirmDeleteButton = By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--label-danger.orangehrm-button-margin");



    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getNumberOfRecords() throws InterruptedException {
        String text= ElementActions.getTheText(driver, numberOfRecords).replaceAll("[^0-9]", "");
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public AddUserPage clickOnAddButton() {
        ElementActions.clickOnElement(driver, addButton);
        return new AddUserPage(driver);
    }

    public AdminPage enterUsername(String username) {
        ElementActions.type(driver, userNameSearchField, username);
        return this;
    }
    public AdminPage enterEmployeeName(String empName) throws InterruptedException {
        ElementActions.type(driver, employeeNameSearchField, empName);
        Thread.sleep(3000);
        ElementActions.clickOnElement(driver, employeeNameSuggestions);
        return this;
    }

    public AdminPage selectUserRole(String role) {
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

    public AdminPage selectStatus(String status) {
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
    public AdminPage searchForUser(String username, String role, String empName, String status) throws InterruptedException {
        enterUsername(username);
        selectUserRole(role);
        enterEmployeeName(empName);
        selectStatus(status);
        clickOnSearchButton();
        return this;
    }
    public AdminPage clickOnSearchButton() {
        ElementActions.clickOnElement(driver, searchButton);
        return this;
    }
    public AdminPage clickOnDeleteButton() {
        ElementActions.clickOnElement(driver, deleteButton);
        return this;
    }
    public AdminPage clickOnConfirmDeleteButton() {
        ElementActions.clickOnElement(driver, confirmDeleteButton);
        return this;
    }

}
