import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import driver.GUIDriver;

public class LoginTests {

    @Test
    public void testSuccessfulLogin() {
        new LoginPage(GUIDriver.getDriver())
                .enterUsername("standard_user")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateSuccessfulLogin();

    }

    @Test
    public void testFailedLogin() {
        new LoginPage(GUIDriver.getDriver())
                .enterUsername("standard_udser")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .validateFailedLogin();

    }

    @BeforeClass
    public void setUp() {
        GUIDriver.initializeDriver("chrome");
        LoginPage loginPage = new LoginPage(GUIDriver.getDriver());
        loginPage.goToLoginPage();
    }

    @AfterClass
    public void tearDown() {
        GUIDriver.quitDriver();
    }
}
