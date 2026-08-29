package hooks;

import drivers.DriverFactory;
import drivers.DriverManager;
import drivers.DriverManagerFactory;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import utils.ConfigManager;

public class Hooks {

    private static final Logger LOG = LogManager.getLogger("Hooks");

    @BeforeAll
    public static void beforeAll() {
        LOG.info("beforeSuite executing...");
        ConfigManager.loadProperties();
        LOG.info("beforeSuite ended...");
    }

    @Before
    public void before() {
        LOG.info("beforeMethod executing...");
        String platform = ConfigManager.getProperty("platform");
        DriverManager driverManager = DriverManagerFactory.getDriverManager(platform);
        driverManager.createWebDriver();
        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver);
        LOG.info("beforeMethod ended...");
    }
}
