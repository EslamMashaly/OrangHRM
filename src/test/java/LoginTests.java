import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests {
    private WebDriver driver;

    @Test
    public void testSuccessfulLogin() {
        new LoginPage(driver)
                .enterUsername("standard_user")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateSuccessfulLogin();

    }

    @Test
    public void testFailedLogin() {
        new LoginPage(driver)
                .enterUsername("standard_udser")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateFailedLogin();

    }

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
