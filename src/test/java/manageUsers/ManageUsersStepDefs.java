package manageUsers;

import driver.GUIDriver;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.AddUserPage;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.Assertions;
import utils.readers.PropertiesReader;

public class ManageUsersStepDefs {

private WebDriver driver;
    private LoginPage loginPage;
    private AdminPage adminPage;
    private AddUserPage addUserPage;
    private DashboardPage dashboardPage;
    private int initialCount;
    private int updatedCount;

    @Before(order=1)
    public void init() {
        driver = GUIDriver.getDriver();
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);
        addUserPage = new AddUserPage(driver);
        dashboardPage = new DashboardPage(driver);
    }

    @Given("user navigates to url {string}")
    public void user_navigates_to_url(String url) {
        loginPage.goToLoginPage(PropertiesReader.pathsData.getProperty(url));
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String userName, String Password) {
        loginPage.enterUsername(PropertiesReader.pathsData.getProperty(userName));
        loginPage.enterPassword(PropertiesReader.pathsData.getProperty(Password));
    }

    @And("user clicks on the login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clickOnLoginButton();
    }

    @And("user clicks on the Admin tab")
    public void user_clicks_on_the_admin_tab() {
        dashboardPage.goToAdminPage();
    }

    @And("user gets the number of records found")
    public void user_gets_the_number_of_records_found() throws InterruptedException {
        initialCount = adminPage.getNumberOfRecords();
    }

    @And("user clicks on the Add button")
    public void user_clicks_on_the_add_button() throws InterruptedException {
        adminPage.clickOnAddButton();
    }

    @And("user fills required data with: role {string}, employee {string}, username {string}, status {string}, password {string}, confirm password {string}")
    public void user_fills_required_data(String role, String employee, String username, String status, String password, String confirmPassword) throws InterruptedException {
        addUserPage.selectUserRole(role)
                .enterEmployeeName(employee)
                .enterUsername(username)
                .selectStatus(status)
                .enterPassword(password)
                .confirmPassword(confirmPassword);
    }

    @And("user clicks on the Save button")
    public void user_clicks_on_the_save_button() {
        addUserPage.clickOnSaveButton();
    }

    @Then("the number of records should increase by 1")
    public void the_number_of_records_should_increase_by_1() throws InterruptedException {
        updatedCount = adminPage.getNumberOfRecords();
        Assertions.validateEquals(updatedCount, initialCount + 1, "User count did not increase!");
    }

    @When("user searches for user with username {string}, role {string}, employee {string}, and status {string}")
    public void user_searches_for_user(String username, String role, String empName, String status) throws InterruptedException {
        adminPage.searchForUser(username, role, empName, status);
    }

    @And("user deletes the user")
    public void user_deletes_the_user() {
        adminPage.clickOnDeleteButton()
                .clickOnConfirmDeleteButton();
    }

    @Then("the number of records should decrease by 1")
    public void the_number_of_records_should_decrease_by_1() throws InterruptedException {
        int finalCount = adminPage.getNumberOfRecords();
        Assertions.validateEquals(finalCount, updatedCount - 1, "User count did not decrease!");
    }
}

