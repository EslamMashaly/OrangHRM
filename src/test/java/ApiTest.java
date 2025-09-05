import driver.GUIDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Assertions;
import utils.BrowserActions;
import utils.CandidateApiHelper;
import utils.readers.PropertiesReader;

public class ApiTest {

    @Test
    public void testSuccessfulLogin() throws InterruptedException {
        new LoginPage(GUIDriver.getDriver())
                .goToLoginPage(PropertiesReader.pathsData.getProperty("url"))
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickOnLoginButton()
                .goToRecruitmentPage();
        String sessionCookie = BrowserActions.getCookie(GUIDriver.getDriver(), "orangehrm");
        int candidateId = CandidateApiHelper.addCandidate(sessionCookie);
        CandidateApiHelper.deleteCandidate(sessionCookie, candidateId);

    }

    @BeforeClass
    public void setUp() {
        GUIDriver.initializeDriver(PropertiesReader.pathsData.getProperty("browser"));
    }
    @AfterClass
    public void tearDown() {
        GUIDriver.quitDriver();
    }

}
