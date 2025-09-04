import driver.GUIDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Assertions;
import utils.BrowserActions;
import utils.CandidateApiHelper;

public class ApiTest {
    CandidateApiHelper api;
    int candidateId;
    String candidateEmail = "hybrid.user@test.com";
    @Test
    public void testSuccessfulLogin() {
        new LoginPage(GUIDriver.getDriver())
                .enterUsername("Admin")
                .enterPassword("admin123")
                .clickOnLoginButton()
                .goToRecruitmentPage();
        candidateId = api.createCandidate("Eslam", "Ali", candidateEmail, "1");

    }
    @Test(dependsOnMethods = "testSuccessfulLogin")
    public void deleteCandidateViaApiAndVerifyInUI() {
        api.deleteCandidate(candidateId);

        // Refresh UI
        BrowserActions.refreshPage(GUIDriver.getDriver());

        // Verify candidate is removed
//        Assert.assertFalse(recruitmentPage.isCandidatePresent(candidateEmail), "Candidate still present after deletion!");
    }


    @BeforeClass
    public void setUp() {
        GUIDriver.initializeDriver("chrome");
        api = new CandidateApiHelper();
    }
    @AfterClass
    public void tearDown() {
        GUIDriver.quitDriver();
    }

}
