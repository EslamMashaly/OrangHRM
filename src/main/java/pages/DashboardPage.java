package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementActions;

public class DashboardPage {
    private WebDriver driver;
    private final By adminTab = By.xpath("//span[normalize-space()='Admin']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public AdminPage goToAdminPage() {
        ElementActions.clickOnElement(driver, adminTab);
        return new AdminPage(driver);
    }
}
