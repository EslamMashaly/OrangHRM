import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DriverManager;

public class LoginTests {

    @Test
    public void testSuccessfulLogin() {
        new LoginPage(DriverManager.getDriver())
                .enterUsername("standard_user")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateSuccessfulLogin();

    }

    @Test
    public void testFailedLogin() {
        new LoginPage(DriverManager.getDriver())
                .enterUsername("standard_udser")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateFailedLogin();

    }

    @BeforeClass
    public void setUp() {
        DriverManager.initializeDriver("chrome");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.goToLoginPage();
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
