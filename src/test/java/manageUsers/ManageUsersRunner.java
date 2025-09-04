package manageUsers;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/manageUsers",
        glue = {""},
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json",
        },
        monochrome = true
)

public class ManageUsersRunner extends AbstractTestNGCucumberTests {
}

