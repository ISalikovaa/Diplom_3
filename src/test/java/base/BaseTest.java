package base;

import helpers.UserApiClient;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

import static helpers.WebDriverFactory.getDriver;

public abstract class BaseTest {

    protected WebDriver driver;
    protected UserApiClient apiClient = new UserApiClient();
    protected String accessToken;

    protected void initDriver(String browser) {
        driver = getDriver(browser);
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(3));
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDownBase() {
        if (accessToken != null && !accessToken.isEmpty()) {
            apiClient.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}
