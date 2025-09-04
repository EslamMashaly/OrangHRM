import driver.GUIDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.readers.PropertiesReader;

public class HooksHandler {
    @Before(order=0)
        public void setUp() {
        GUIDriver.initializeDriver(PropertiesReader.pathsData.getProperty("browser"));
    }
    @After
public void tearDown() {
        GUIDriver.quitDriver();
    }
}
